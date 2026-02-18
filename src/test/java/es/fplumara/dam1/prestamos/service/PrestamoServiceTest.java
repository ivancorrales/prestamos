package es.fplumara.dam1.prestamos.service;

import es.fplumara.dam1.prestamos.exception.MaterialNoDisponibleException;
import es.fplumara.dam1.prestamos.exception.NoEncontradoException;
import es.fplumara.dam1.prestamos.model.EstadoMaterial;
import es.fplumara.dam1.prestamos.model.Material;
import es.fplumara.dam1.prestamos.model.Portatil;
import es.fplumara.dam1.prestamos.model.Prestamo;
import es.fplumara.dam1.prestamos.repository.BaseRepository;
import es.fplumara.dam1.prestamos.repository.MaterialRepositoryImpl;
import es.fplumara.dam1.prestamos.repository.PrestamoRepositoryImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static es.fplumara.dam1.prestamos.model.Material.getEstado;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PrestamoServiceTest {

    @Mock
    private BaseRepository<Material> materialRepository;
    @Mock
    private BaseRepository<Prestamo> prestamoRepository;
    @InjectMocks
    private PrestamoService prestamoService;

    private final String MaterialId = "M001";
    private final String PROFESSOR = "Ivan";
    private final LocalDate TODAY = LocalDate.now();

    private Material material;

    @BeforeEach
    void setUp() {
        material = new Portatil(MaterialId, "Portatil Aula 1",
                EstadoMaterial.DISPONIBLE, null, 9);
    }


        @Test
        void crearPrestamo_ok_cambiaEstado_y_guarda() {
            // Only mock what's necessary
            when(materialRepository.findById(MaterialId)).thenReturn(Optional.of(material));

            prestamoService.crearPrestamo(MaterialId, PROFESSOR, TODAY);

            assertEquals(EstadoMaterial.PRESTADO, getEstado());
            verify(materialRepository).save(material);
            verify(prestamoRepository).save(any(Prestamo.class));
        }
    }

// - crearPrestamo_materialNoExiste_lanzaNoEncontrado()
    // - crearPrestamo_materialNoDisponible_lanzaMaterialNoDisponible()
    // - devolverMaterial_ok_cambiaADisponible()
    //
    // Requisito: usar mocks de repositorios y verify(...)

