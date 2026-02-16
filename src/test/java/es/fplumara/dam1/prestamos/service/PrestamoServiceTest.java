package es.fplumara.dam1.prestamos.service;

import es.fplumara.dam1.prestamos.model.EstadoMaterial;
import es.fplumara.dam1.prestamos.model.Material;
import es.fplumara.dam1.prestamos.model.Portatil;
import es.fplumara.dam1.prestamos.model.Prestamo;
import es.fplumara.dam1.prestamos.repository.BaseRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PrestamosServiceTest {
    @Mock
    private BaseRepository<Material> materialReposit;
    @Mock
    private BaseRepository<Prestamo> prestamoReposit;
    @InjectMocks
    private PrestamoService prestamoService;
    private Material material;

    // TODO (alumnos): añadir JUnit 5 y Mockito en el pom.xml y completar:
    @BeforeEach
    void setup() {
        material = new Portatil("M001", "Portátil Aula 1", EstadoMaterial.DISPONIBLE, null, 8);
    }

    // - crearPrestamo_ok_cambiaEstado_y_guarda()
    @Test
    void crearPrestamo_ok_cambiaEstado_y_guarda() {
        when(materialReposit.findById("M001")).thenReturn(Optional.of(material));
        // Ejecutar
        prestamoService.crearPrestamo("M001", "Profesor X", LocalDate.now());
        //  Check if the material change estado
        assertEquals(EstadoMaterial.PRESTADO, material.getEstado());
        // check if  llamo save de material y de prestamo
        verify(materialReposit).save(material);
        verify(prestamoReposit).save(any(Prestamo.class));
    }

    // - crearPrestamo_materialNoExiste_lanzaNoEncontrado()
    // - crearPrestamo_materialNoDisponible_lanzaMaterialNoDisponible()
    // - devolverMaterial_ok_cambiaADisponible()
    //
    // Requisito: usar mocks de repositorios y verify(...)
}
