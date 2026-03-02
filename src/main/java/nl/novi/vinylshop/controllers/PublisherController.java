package nl.novi.vinylshop.controllers;


import jakarta.validation.Valid;
import nl.novi.vinylshop.dtos.publisher.PublisherRequestDto;
import nl.novi.vinylshop.dtos.publisher.PublisherResponseDto;
import nl.novi.vinylshop.entities.PublisherEntity;
import nl.novi.vinylshop.helpers.UrlHelper;
import nl.novi.vinylshop.services.PublisherService;
import nl.novi.vinylshop.services.PublisherService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

//GET /publishers - Haalt een lijst van alle publishers op.
//GET /publishers/{id} - Haalt een specifiek publisher op basis van ID op.
//POST /publishers - Creëert een nieuw publisher.
//PUT /publishers/{id} - Werkt een bestaand publisher bij.
//DELETE /publishers/{id} - Verwijdert een publisher.


@RestController
@RequestMapping("/publishers")
public class PublisherController {

    private final PublisherService publisherService;
    private final UrlHelper urlHelper;

    public PublisherController(PublisherService publisherService, UrlHelper urlHelper) {
        this.publisherService = publisherService;
        this.urlHelper = urlHelper;

    }

    @GetMapping
    public ResponseEntity<List<PublisherResponseDto>> getAllPublishers() {
        List<PublisherResponseDto> publishers = publisherService.findAllPublishers();
        return ResponseEntity.ok(publishers);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PublisherResponseDto> getPublisherById(@PathVariable Long id) {
        PublisherResponseDto publisher = publisherService.findPublisherById(id);
        if (publisher == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(publisher);
    }

    @PostMapping
    public ResponseEntity<PublisherResponseDto> createPublisher(
            @RequestBody @Valid PublisherRequestDto publisherDTO) {

        PublisherResponseDto newPublisher = publisherService.createPublisher(publisherDTO);
        return ResponseEntity
                .created(urlHelper.getCurrentUrlWithId(newPublisher.id())) // record getter
                .body(newPublisher);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PublisherResponseDto> updatePublisher(
            @PathVariable Long id,
            @RequestBody @Valid PublisherRequestDto publisherDTO) {

        PublisherResponseDto updatedPublisher = publisherService.updatePublisher(id, publisherDTO);
        if (updatedPublisher == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updatedPublisher);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePublisher(@PathVariable Long id) {
        publisherService.deletePublisher(id);
        return ResponseEntity.noContent().build();
    }
}


