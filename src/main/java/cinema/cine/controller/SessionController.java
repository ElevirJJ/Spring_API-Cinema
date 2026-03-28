package cinema.cine.controller;

import cinema.cine.domain.dto.RoomDTO;
import cinema.cine.domain.dto.SessionDTO;
import cinema.cine.domain.entity.Session;
import cinema.cine.domain.service.SessionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/sesao")
@RequiredArgsConstructor
public class SessionController {

    private final SessionService sessionService;

    @PostMapping
    public ResponseEntity<Void> cadastrar (@RequestBody SessionDTO dto){
        sessionService.cadastroSession(dto);
        return ResponseEntity.ok().build();
    }

    @GetMapping
    public ResponseEntity <List<Session>> get (){
      var listget = sessionService.listar();
        return ResponseEntity.ok(listget);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Session> buscarID (@PathVariable Long id){
        return ResponseEntity.ok(sessionService.buscarSessionPeloID(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> atualizar (@PathVariable Long id, @RequestBody SessionDTO sessionDTO){
        sessionService.uptadeSesseion(id, sessionDTO);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete (@PathVariable Long id){
        sessionService.deleteID(id);
        return ResponseEntity.ok().build();
    }
}
