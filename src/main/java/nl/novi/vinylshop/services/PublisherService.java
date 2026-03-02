package nl.novi.vinylshop.services;

import nl.novi.vinylshop.dtos.publisher.PublisherRequestDto;
import nl.novi.vinylshop.dtos.publisher.PublisherResponseDto;
import nl.novi.vinylshop.entities.GenreEntity;
import nl.novi.vinylshop.entities.PublisherEntity;
import nl.novi.vinylshop.mappers.PublisherDTOMapper;
import nl.novi.vinylshop.repositories.GenreRepository;
import nl.novi.vinylshop.repositories.PublisherRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PublisherService{

    private final PublisherRepository publisherRepository;
    private final PublisherDTOMapper publisherDTOMapper;

    public PublisherService(PublisherRepository publisherRepository, PublisherDTOMapper publisherDTOMapper) {
        this.publisherRepository = publisherRepository;
        this.publisherDTOMapper = publisherDTOMapper;
    }

    public List<PublisherResponseDto> findAllPublishers() {
        List<PublisherEntity> entities = publisherRepository.findAll();
        return publisherDTOMapper.mapToDto(entities);
    }

    public PublisherResponseDto findPublisherById(Long id) {
        PublisherEntity entity = getPublisherById(id);
        return publisherDTOMapper.mapToDto(entity);
    }

    public PublisherResponseDto createPublisher(PublisherRequestDto dto) {
        PublisherEntity entity = publisherDTOMapper.mapToEntity(dto);
        PublisherEntity saved = publisherRepository.save(entity);
        return publisherDTOMapper.mapToDto(saved);
    }

    public PublisherResponseDto updatePublisher(Long id, PublisherRequestDto dto) {
        PublisherEntity existing = getPublisherById(id);
        if (existing != null) {
            existing.setName(dto.name());
            PublisherEntity saved = publisherRepository.save(existing);
            return publisherDTOMapper.mapToDto(saved);
        }
        return null;
    }

    public void deletePublisher(Long id) {
        publisherRepository.deleteById(id);
    }

    private PublisherEntity getPublisherById(Long id){
        Optional<PublisherEntity> publisherEntityOptional = publisherRepository.findById(id);

//        De Optional.orElse() methode haalt de waarde uit de optional, of anders... Dit is één variant om met de Optional om te gaan.
        return publisherEntityOptional.orElse(null);
    }
}
