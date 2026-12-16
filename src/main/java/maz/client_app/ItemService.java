package maz.client_app;

import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ItemService {
    private final RestTemplate restTemplate;

    public List<Item> getAllItems() {
        ResponseEntity<Item[]> response =
                restTemplate.getForEntity(
                        "http://ITEM-MICROSERVICE/item", Item[].class);
        if (response.getStatusCode().is2xxSuccessful()
                && response.getBody() != null) {
            return Arrays.asList(response.getBody());
        } else {
            return null;
        }
    }
}
