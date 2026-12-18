package maz.client_app.dto;

import jakarta.validation.constraints.NotBlank;

public record UpdateItemRequestDTO(
        @NotBlank(message = "item name is required")
        String itemName,
        @NotBlank(message = "item description is required")
        String description
) {
}
