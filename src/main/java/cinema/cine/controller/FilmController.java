package cinema.cine.controller;

import cinema.cine.domain.dto.FilmDTO;
import cinema.cine.domain.entity.Film;
import cinema.cine.domain.service.FilmService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/filme")
@RequiredArgsConstructor
public class FilmController {

    private final FilmService filmService;

    @PostMapping
    public ResponseEntity<Void> cadastrar (@RequestBody FilmDTO dto){
        filmService.cadstrodeFilme(dto);
        return ResponseEntity.ok().build();
    }

    @GetMapping
    public ResponseEntity <List<Film>> getList (){
        var listFilms = filmService.listaFilme();
        return ResponseEntity.ok(listFilms);
    }

    @GetMapping("/{id}")
    public ResponseEntity buscarID (@PathVariable Long id){
        return ResponseEntity.ok(filmService.buscarFilmePeloID(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> atualizar (@PathVariable Long id, @RequestBody FilmDTO dto){
        filmService.updateFilme(id,dto);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
        public ResponseEntity<Void> delete (@PathVariable Long id){
        filmService.deleteID(id);
        return ResponseEntity.ok().build();
    }


}
