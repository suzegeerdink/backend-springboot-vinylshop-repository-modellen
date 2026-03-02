package nl.novi.vinylshop.mappers;

import nl.novi.vinylshop.dtos.publisher.PublisherRequestDto;
import nl.novi.vinylshop.dtos.publisher.PublisherResponseDto;
import nl.novi.vinylshop.entities.PublisherEntity;
import org.springframework.stereotype.Component;


import java.util.ArrayList;
import java.util.List;

@Component
public class PublisherDTOMapper implements DTOMapper<PublisherResponseDto, PublisherRequestDto, PublisherEntity>{

    @Override
    public PublisherResponseDto mapToDto(PublisherEntity publisher) {
        if (publisher == null) return null;

        return new PublisherResponseDto(
                publisher.getId(),
                publisher.getName(),
                publisher.getAddress(),
                publisher.getContactDetails()
        );
    }

    @Override
    public List<PublisherResponseDto> mapToDto(List<PublisherEntity> publishers) {
        if (publishers == null) return List.of();

        List<PublisherResponseDto> dtoList = new ArrayList<>();
        for (PublisherEntity publisher : publishers) {
            dtoList.add(mapToDto(publisher));
        }
        return dtoList;
    }

    @Override
    public PublisherEntity mapToEntity(PublisherRequestDto dto) {
        if (dto == null) return null;

        PublisherEntity entity = new PublisherEntity();
        entity.setName(dto.name());
        return entity;
    }
}
