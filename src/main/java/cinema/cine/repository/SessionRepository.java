package cinema.cine.repository;

import cinema.cine.domain.entity.Film;
import cinema.cine.domain.entity.Room;
import cinema.cine.domain.entity.Session;
import cinema.cine.domain.generoEnum.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDateTime;
public interface SessionRepository extends JpaRepository<Session, Long> {

    boolean existsByFilmAndRoomAndCategoria(
            Film film,
            Room room,
            Categoria categoria
    );

    boolean existsByHorario(LocalDateTime horario);

}
