package cinema.cine.controller;

import cinema.cine.domain.dto.RoomDTO;
import cinema.cine.domain.entity.Room;
import cinema.cine.domain.service.RommService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/sala")
@RequiredArgsConstructor
public class RoomController {

    private final RommService rommService;

    @PostMapping
    public ResponseEntity<Void> cadastrar (@RequestBody RoomDTO dto){
        rommService.cadastroRomm(dto);
        return ResponseEntity.ok().build();
    }

    @GetMapping
    public ResponseEntity <List<Room>> getList (){
        var listRoom = rommService.listRomm();
        return ResponseEntity.ok(listRoom);
    }

    @GetMapping("/{id}")
    public ResponseEntity bucarID (@PathVariable Long id){
        return ResponseEntity.ok(rommService.buscarRoomPeloID(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> atualizar (@PathVariable Long id, @RequestBody RoomDTO dto){
        rommService.updateRomm(id, dto);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete (@PathVariable Long id){
        rommService.deleteID(id);
        return ResponseEntity.ok().build();
    }
}
