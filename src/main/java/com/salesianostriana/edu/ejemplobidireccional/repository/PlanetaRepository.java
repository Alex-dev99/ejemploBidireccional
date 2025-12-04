package com.salesianostriana.edu.ejemplobidireccional.repository;

import com.salesianostriana.edu.ejemplobidireccional.model.Planeta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PlanetaRepository extends JpaRepository<Planeta, Long> {

    Optional<Planeta> findByNombre(String nombre);

    List<Planeta> findByTipo(String tipo);

    List<Planeta> findByNombreContainingIgnoreCase(String texto);

    @Query("SELECT p FROM Planeta p WHERE SIZE(p.observaciones) > :minObservaciones")
    List<Planeta> findPlanetasConMasDeNObservaciones(int minObservaciones);

    @Query("SELECT DISTINCT p FROM Planeta p LEFT JOIN FETCH p.observaciones WHERE p.id = :id")
    Optional<Planeta> findByIdWithObservaciones(Long id);

    @Query("SELECT p.tipo, COUNT(p) FROM Planeta p GROUP BY p.tipo")
    List<Object[]> contarPlanetasPorTipo();
}