package nl.novi.vinylshop.dtos.genre;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record GenreRequestDto(
        @NotBlank(message = "Naam mag niet leeg zijn")

        @Size(min = 2, max = 100, message = "Naam moet tussen 2 en 100 tekens zijn.")
        String name,

        @Size(max = 255, message = "Beschrijving mag maximaal 255 tekens bevatten.")
        String description
) {
}
