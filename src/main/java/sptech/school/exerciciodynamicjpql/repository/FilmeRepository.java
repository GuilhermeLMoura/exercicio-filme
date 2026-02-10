package sptech.school.exerciciodynamicjpql.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import sptech.school.exerciciodynamicjpql.entity.Filme;

import java.time.LocalDate;
import java.util.List;

public interface FilmeRepository extends JpaRepository<Filme,Integer> {

    @Query("SELECT f FROM Filme f WHERE f.dataLancamento >= :dataInicio AND f.dataLancamento <= :dataFim")
    List<Filme> buscarPorData(LocalDate dataInicio,LocalDate dataFim);

//    List<Filme> findByDataLancamentoBetween (LocalDate dataInicio, LocalDate dataFim);
    @Query("SELECT f FROM Filme AS f WHERE f.titulo ilike %:titulo%")
    List<Filme> buscarPorTitulo(String titulo);

    @Query("SELECT f FROM Filme AS f WHERE f.custoProducao = MIN(f.custoProducao)")
    Filme buscaMenorCusto();

}