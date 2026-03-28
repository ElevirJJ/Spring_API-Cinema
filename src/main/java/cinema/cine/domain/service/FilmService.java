package cinema.cine.domain.service;

import cinema.cine.domain.dto.FilmDTO;
import cinema.cine.domain.entity.Film;
import cinema.cine.repository.FilmRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FilmService {

    private final FilmRepository filmRepository;


    public void cadstrodeFilme (FilmDTO filmDTO){

        if (filmDTO.classificacaoIndicativa() < 18){
            throw new RuntimeException("classificação indicativa acima de 18 anos.");
        }

        Film film = new Film();
        film.setTitulo(filmDTO.titulo());
        film.setGenero(filmDTO.genero());
        film.setDuracao(filmDTO.duracao());
        film.setClassificacaoIndicativa(filmDTO.classificacaoIndicativa());
        filmRepository.save(film);
    }

    public List<Film> listaFilme (){
        return filmRepository.findAll();
    }

    public Film buscarFilmePeloID (Long id){
        return filmRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("id não encontrado"));
    }

    public void deleteID (Long id){
        if (filmRepository.existsById(id)){
            filmRepository.deleteById(id);
        }else {
            throw new RuntimeException("filme com o " + id + "não existir");
        }
    }

    public void updateFilme (Long id, FilmDTO filmDTO){
        Film filmEntity = buscarFilmePeloID(id);

        filmEntity.setTitulo(filmDTO.titulo() != null ? filmDTO.titulo() : filmEntity.getTitulo());
        filmEntity.setGenero(filmDTO.genero() != null ? filmDTO.genero() : filmEntity.getGenero());
        filmEntity.setDuracao(filmDTO.duracao() != null ? filmDTO.duracao() : filmEntity.getDuracao());
        filmEntity.setClassificacaoIndicativa(filmDTO.classificacaoIndicativa() != null ? filmDTO.classificacaoIndicativa() : filmEntity.getClassificacaoIndicativa());

        filmRepository.save(filmEntity);
    }



}
