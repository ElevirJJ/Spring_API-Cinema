package cinema.cine.domain.service;

import cinema.cine.domain.dto.RoomDTO;
import cinema.cine.domain.entity.Film;
import cinema.cine.domain.entity.Room;
import cinema.cine.repository.RoomRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RommService {

    private final RoomRepository roomRepository;

    public void cadastroRomm(RoomDTO roomDTO){
        Room room = new Room();
        room.setNome(roomDTO.nome());
        room.setCapacidade(roomDTO.capacidade());
        roomRepository.save(room);
    }

    public List<Room> listRomm (){
        return roomRepository.findAll();
    }

    public Room buscarRoomPeloID (Long id){
        return roomRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(id + " não existir no banco "));
    }

    public void deleteID (Long id){
        if (roomRepository.existsById(id)){
            roomRepository.deleteById(id);
        }else {
            throw new RuntimeException("sala com o " + id + "não existir");
        }
    }

    public void updateRomm (Long id, RoomDTO roomDTO){
        Room roomEmtity = buscarRoomPeloID(id);

        roomEmtity.setNome(roomDTO.nome() != null ? roomDTO.nome() : roomEmtity.getNome());
        roomEmtity.setCapacidade(roomDTO.capacidade() != null ? roomDTO.capacidade() : roomEmtity.getCapacidade());

        roomRepository.save(roomEmtity);
    }
}
