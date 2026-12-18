package maz.client_app.service;

import maz.client_app.exception.ConflictException;
import maz.client_app.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class ClientAppService {
    //    centralize remote error translation
//    For connection failures, catch ResourceAccessException and throw ServiceCommunicationException.
    private RuntimeException handleRemoteException(
            org.springframework.web.client.RestClientResponseException ex) {

        if (ex.getStatusCode().value() == 404) {
            return new ResourceNotFoundException("Item not found");
        }

        if (ex.getStatusCode().value() == 409) {
            return new ConflictException("An item with that name already exists");
        }

        return new RuntimeException("Item service returned an error");
    }
}
