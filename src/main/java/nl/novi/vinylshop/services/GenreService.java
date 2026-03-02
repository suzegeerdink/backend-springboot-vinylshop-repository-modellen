package nl.novi.vinylshop.services;

import nl.novi.vinylshop.dtos.genre.GenreRequestDto;
import nl.novi.vinylshop.dtos.genre.GenreResponseDto;
import nl.novi.vinylshop.entities.GenreEntity;
import nl.novi.vinylshop.mappers.GenreDTOMapper;
import nl.novi.vinylshop.repositories.GenreRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class GenreService {

    private final GenreRepository genreRepository;
    private final GenreDTOMapper genreDTOMapper;


    public GenreService(GenreRepository genreRepository, GenreDTOMapper genreDTOMapper) {
        this.genreRepository = genreRepository;
        this.genreDTOMapper = genreDTOMapper;
    }


    public List<GenreResponseDto> findAllGenres() {
        List<GenreEntity> entities = genreRepository.findAll();
        return genreDTOMapper.mapToDto(entities); // map entity list naar DTO list
    }


    public GenreResponseDto findGenreById(Long id) {
        GenreEntity entity = getGenreById(id);
        return genreDTOMapper.mapToDto(entity); // map naar DTO
    }


    public GenreResponseDto createGenre(GenreRequestDto genreDTO) {
        GenreEntity genreEntity = genreDTOMapper.mapToEntity(genreDTO);
        genreEntity = genreRepository.save(genreEntity);
        return genreDTOMapper.mapToDto(genreEntity);
    }

    public GenreResponseDto updateGenre(Long id, GenreRequestDto inputDto) {
        GenreEntity existing = getGenreById(id);
        if (existing != null) {

            existing.setName(inputDto.name());
            existing.setDescription(inputDto.description());
            GenreEntity saved = genreRepository.save(existing);
            return genreDTOMapper.mapToDto(saved);
        }
        return null;
    }


    public void deleteGenre(Long id) {
        genreRepository.deleteById(id);
    }

    private GenreEntity getGenreById(Long id){
        Optional<GenreEntity> genreEntityOptional = genreRepository.findById(id);

//        Een if-statement waar je expliciet de Optional.isPresent() of Optional.isEmpty() checkt, is één variant om met de optional om te gaan.
        if(genreEntityOptional.isPresent()){
            return genreEntityOptional.get();
        } else {
            return null;
        }
    }
}
