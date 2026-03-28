package cinema.cine.domain.service;

import cinema.cine.domain.dto.SessionDTO;
import cinema.cine.domain.entity.Film;
import cinema.cine.domain.entity.Room;
import cinema.cine.domain.entity.Session;
import cinema.cine.repository.SessionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
public class SessionService {

    private final SessionRepository sessionRepository;
    private final FilmService filmService;
    private final RommService roomService;

    public void cadastroSession(SessionDTO dto) {

        Film film = filmService.buscarFilmePeloID(dto.film().id());
        Room room = roomService.buscarRoomPeloID(dto.room().id());

        if (sessionRepository.existsByFilmAndRoomAndCategoria(film, room, dto.categoria())){
            throw new RuntimeException("já existir uma mesma sessão criada.");
        }

        if (sessionRepository.existsByHorario(dto.horario())){
            throw new RuntimeException("já existir uma sessão criada com esse horario.");
        }

        Session session = new Session();
        session.setHorario(dto.horario());
        session.setPrecoIngresso(dto.precoIngresso());
        session.setCategoria(dto.categoria());
        session.setFilm(film);
        session.setRoom(room);

        sessionRepository.save(session);
    }

    public List<Session> listar() {
        return sessionRepository.findAll();
    }


    public Session buscarSessionPeloID (Long id){
        return sessionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(id + "não existir no banco"));
    }

    public void deleteID(Long id){
        if (sessionRepository.existsById(id)){
            sessionRepository.deleteById(id);
        }else {
            throw new RuntimeException("sessão com o " + id + "não existir");
        }
    }

    public void uptadeSesseion(Long id, SessionDTO dto){
        Session sessionEntity = buscarSessionPeloID(id);

        sessionEntity.setHorario(dto.horario() != null ? dto.horario() : sessionEntity.getHorario());
        sessionEntity.setPrecoIngresso(dto.precoIngresso() != null ? dto.precoIngresso() : sessionEntity.getPrecoIngresso());
        sessionEntity.setCategoria(dto.categoria() != null ? dto.categoria() : sessionEntity.getCategoria());
        sessionEntity.setFilm(filmService.buscarFilmePeloID(dto.film().id()));
        sessionEntity.setRoom(roomService.buscarRoomPeloID(dto.room().id()));
        sessionRepository.save(sessionEntity);

    }


}

