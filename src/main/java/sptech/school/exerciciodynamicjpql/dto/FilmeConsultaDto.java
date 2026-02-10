package sptech.school.exerciciodynamicjpql.dto;

import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Data
public class FilmeConsultaDto {

    private Integer id;
    private String titulo;
    private String genero;
    private LocalDate dataLancamento;
    private Double custoProducao;
    private Integer nota;
    private String analise;

    public String getAnalise() {

        if(nota < 5){
            return "Flopou!";
        }
        else if(nota < 8){
            return "Sessão da tarde";
        }
        return "Absolute cinema!";

    }
}