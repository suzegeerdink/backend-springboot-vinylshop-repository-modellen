package nl.novi.vinylshop.mappers;

import nl.novi.vinylshop.dtos.genre.GenreRequestDto;
import nl.novi.vinylshop.dtos.genre.GenreResponseDto;
import nl.novi.vinylshop.entities.GenreEntity;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class GenreDTOMapper implements DTOMapper<GenreResponseDto, GenreRequestDto, GenreEntity> {
    @Override
    public GenreResponseDto mapToDto(GenreEntity model) {
        if (model == null) return null;

        return new GenreResponseDto(
                model.getId(),
                model.getName(),
                model.getDescription()
        );
    }

    @Override
    public List<GenreResponseDto> mapToDto(List<GenreEntity> models) {
        if (models == null) return List.of();

    List<GenreResponseDto> dtoList = new ArrayList<>();
    for (GenreEntity model : models) {
        dtoList.add(mapToDto(model));
    }
    return dtoList;
    }

    @Override
    public GenreEntity mapToEntity(GenreRequestDto genreModel) {
        if (genreModel == null) return null;

        GenreEntity entity = new GenreEntity();
        entity.setName(genreModel.name());
        entity.setDescription(genreModel.description());
        return entity;
    }
}
