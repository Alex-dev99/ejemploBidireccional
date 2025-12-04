package com.salesianostriana.edu.ejemplobidireccional;

import com.salesianostriana.edu.ejemplobidireccional.model.Planeta;
import com.salesianostriana.edu.ejemplobidireccional.model.Observacion;
import com.salesianostriana.edu.ejemplobidireccional.repository.PlanetaRepository;
import com.salesianostriana.edu.ejemplobidireccional.repository.ObservacionRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class TestBidireccional implements CommandLineRunner {

    private final PlanetaRepository planetaRepository;
    private final ObservacionRepository observacionRepository;

    public TestBidireccional(PlanetaRepository planetaRepository,
                             ObservacionRepository observacionRepository) {
        this.planetaRepository = planetaRepository;
        this.observacionRepository = observacionRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("\n=== DEMOSTRACION BIDIRECCIONAL ===\n");

        Planeta neptuno = new Planeta("Neptuno", "gaseoso");

        Observacion obs1 = new Observacion(
                LocalDate.now(),
                "Primera observación de Neptuno"
        );

        Observacion obs2 = new Observacion(
                LocalDate.now().minusDays(1),
                "Avistamiento de Triton, su luna principal"
        );

        neptuno.agregarObservacion(obs1);
        neptuno.agregarObservacion(obs2);

        planetaRepository.save(neptuno);
        System.out.println("✅ Planeta guardado: " + neptuno.getNombre());

        planetaRepository.findByNombre("Marte")
                .ifPresent(marte -> {
                    System.out.println("\n✅ Marte encontrado: " + marte.getNombre());
                    System.out.println("   Tipo: " + marte.getTipo());
                });

        System.out.println("\n✅ Planetas gaseosos:");
        planetaRepository.findByTipo("gaseoso")
                .forEach(p -> System.out.println("   - " + p.getNombre()));

        System.out.println("\n✅ Observaciones de Saturno:");
        planetaRepository.findByNombre("Saturno")
                .ifPresent(saturno -> {
                    observacionRepository.findByPlanetaId(saturno.getId())
                            .forEach(o -> System.out.println("   - " + o.getFecha() + ": " + o.getDescripcion()));
                });

        System.out.println("\n✅ Estadísticas:");
        planetaRepository.contarPlanetasPorTipo()
                .forEach(arr -> System.out.println("   Tipo " + arr[0] + ": " + arr[1] + " planetas"));

        System.out.println("\n=== FIN DEMOSTRACIÓN ===\n");
    }
}