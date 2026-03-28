package cinema.cine.domain.dto;

public record FilmDTO(
                      Long id,
                      String titulo,
                      String genero,
                      Integer duracao,
                      Integer classificacaoIndicativa) {
}
