package maz.client_app.dto;

public record ItemResponseDTO(
        Long itemId,
        String itemName,
        String description
) {
}
