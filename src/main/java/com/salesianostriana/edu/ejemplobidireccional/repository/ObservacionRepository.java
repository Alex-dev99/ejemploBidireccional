package com.salesianostriana.edu.ejemplobidireccional.repository;

import com.salesianostriana.edu.ejemplobidireccional.model.Observacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface ObservacionRepository extends JpaRepository<Observacion, Long> {

    List<Observacion> findByPlanetaId(Long planetaId);

    List<Observacion> findByFecha(LocalDate fecha);

    List<Observacion> findByFechaAfter(LocalDate fecha);

    List<Observacion> findByFechaBetween(LocalDate inicio, LocalDate fin);

    List<Observacion> findByDescripcionContainingIgnoreCase(String texto);

    @Query("SELECT o FROM Observacion o ORDER BY o.fecha DESC, o.id DESC")
    List<Observacion> findUltimasObservaciones();

    @Query("SELECT o FROM Observacion o JOIN FETCH o.planeta WHERE o.id = :id")
    Optional<Observacion> findByIdWithPlaneta(Long id);

    @Query("SELECT o.planeta.nombre, COUNT(o) FROM Observacion o GROUP BY o.planeta.nombre ORDER BY COUNT(o) DESC")
    List<Object[]> contarObservacionesPorPlaneta();

    @Query("SELECT o FROM Observacion o WHERE o.planeta.nombre = :nombrePlaneta")
    List<Observacion> findByNombrePlaneta(String nombrePlaneta);

    @Query("SELECT o FROM Observacion o WHERE o.planeta.tipo = :tipoPlaneta")
    List<Observacion> findByTipoPlaneta(String tipoPlaneta);
}