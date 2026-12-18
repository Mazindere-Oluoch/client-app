package maz.client_app.service;

import lombok.RequiredArgsConstructor;
import maz.client_app.dto.CreateItemRequestDTO;
import maz.client_app.dto.ItemResponseDTO;
import maz.client_app.dto.UpdateItemRequestDTO;
import maz.client_app.exception.ConflictException;
import maz.client_app.exception.ResourceNotFoundException;
import maz.client_app.exception.ServiceCommunicationException;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ItemService {
    private final RestTemplate restTemplate;
    private static final String ITEM_API = "http://ITEM-MICROSERVICE/item";

    public List<ItemResponseDTO> getAllItems() {
        ResponseEntity<ItemResponseDTO[]> response =
               execute(()-> restTemplate.getForEntity( //get all- getForEntity
                        ITEM_API, ItemResponseDTO[].class));

        ItemResponseDTO[] items = response.getBody();
        return items == null ? List.of() : Arrays.asList(items);
    }

    public ItemResponseDTO getItemById(Long id) {
        return execute(()->  restTemplate.getForObject( //get one- getForObject
                ITEM_API + "/{id}",
                ItemResponseDTO.class,
                id));
    }

    public ItemResponseDTO createItem(CreateItemRequestDTO requestDTO) {
        return execute(()-> restTemplate.postForObject(
                ITEM_API,
                requestDTO,
                ItemResponseDTO.class));
    }

    public ItemResponseDTO updateItem(Long id, UpdateItemRequestDTO requestDTO) {
        return execute(()-> restTemplate.exchange(
                ITEM_API + "/{id}",
                org.springframework.http.HttpMethod.PUT,
                new org.springframework.http.HttpEntity<>(requestDTO),
                ItemResponseDTO.class,
                id).getBody());
    }
    /*NOTE: exchange() for updating lets u specify the HTTP method, req body & res type.
    * don't return null when the response is unsuccessful. RestTemplate throws an exception for
    unsuccessful HTTP responses by default.*/

    public void deleteItem(Long id) {
        execute(()-> {
            restTemplate.delete(ITEM_API + "/{id}", id);
            return null;
        });
    }

    private <T> T execute(java.util.function.Supplier<T> action) {
        try {
            return action.get();

        } catch (org.springframework.web.client.ResourceAccessException ex) {
            throw new ServiceCommunicationException(
                    "Unable to communicate with Item MS", ex
            );

        } catch (org.springframework.web.client.RestClientResponseException ex) {
            int status = ex.getStatusCode().value();
            if (status == 404) {
                throw new ResourceNotFoundException("Item not found");
            }

            if (status == 409) {
                throw new ConflictException("An item with that name already exists");
            }

            if (status >= 500) {
                throw new ServiceCommunicationException("Item MS encountered an error", ex);
            }
            throw new RuntimeException("Item MS rejected the request");
        }
    }


}
