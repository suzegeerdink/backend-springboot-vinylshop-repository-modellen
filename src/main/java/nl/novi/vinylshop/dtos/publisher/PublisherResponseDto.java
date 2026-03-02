package nl.novi.vinylshop.dtos.publisher;

public record PublisherResponseDto(
        long id,
        String name,
        String address,
        String contactDetails) {
}
