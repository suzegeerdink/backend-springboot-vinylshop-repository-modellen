package nl.novi.vinylshop.dtos.publisher;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record PublisherRequestDto(
        @NotBlank(message = "Naam mag niet leeg zijn.")

        @Size(max = 50, message = "Naam mag niet groter zijn dan 50 tekens.")
        String name
) {
}
