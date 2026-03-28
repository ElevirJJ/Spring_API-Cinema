package cinema.cine.domain.dto;

import cinema.cine.domain.generoEnum.Categoria;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record SessionDTO(
        LocalDateTime horario,
        BigDecimal precoIngresso,
        FilmDTO film,
        RoomDTO room,
        @NotNull(message = " categoria obrigatoria ")
        Categoria categoria
) {}

