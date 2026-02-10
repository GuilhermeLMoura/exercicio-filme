package sptech.school.exerciciodynamicjpql.dto;

import jakarta.validation.constraints.*;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Data
public class FilmeCriacaoDto {
    @NotBlank
    @NotEmpty
    private String titulo;

    @NotBlank
    @NotEmpty
    private String genero;

    @NotNull
    @PastOrPresent
    private LocalDate dataLancamento;

    @NotNull
    @DecimalMin("20000000.50")
    private Double custoProducao;

    @NotNull
    @Min(1)
    @Max(10)
    private Integer nota;
}
