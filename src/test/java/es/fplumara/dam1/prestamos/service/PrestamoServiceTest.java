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

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PrestamoServiceTest {

    @Mock
    private MaterialRepositoryImpl materialRepository;
    @Mock
    private PrestamoRepositoryImpl prestamoBaseRepository;
    @InjectMocks
    private PrestamoService prestamoService;

    private Material disponibleMaterial;
    private Material materialPrestado;
    private final String MaterialID = "M001";
    private final String PROFESSOR = "Ivan";
    private final LocalDate TODAY = LocalDate.now();

    @BeforeEach
    void setUp() {
        disponibleMaterial = new Portatil(MaterialID, "Portatil Aula 1",
                EstadoMaterial.DISPONIBLE, null, 9);
        materialPrestado = new Portatil(MaterialID, "Portatil Aula 1",
                EstadoMaterial.PRESTADO, null, 9);
    }

    @Test
    void crearPrestamo_ok_cambiaEstado_y_guarda() {
        // Arrange
        when(materialRepository.findById(MaterialID)).thenReturn(Optional.of(disponibleMaterial));
        Prestamo prestamo = prestamoService.crearPrestamo();
        assertEquals(EstadoMaterial.PRESTADO, disponibleMaterial.getEstado());
         verify(materialRepository).save(disponibleMaterial);
        verify(materialRepository).save(any(Material.class));
        verify(prestamoBaseRepository).save(any(Prestamo.class));



    }
}

// - crearPrestamo_materialNoExiste_lanzaNoEncontrado()
    // - crearPrestamo_materialNoDisponible_lanzaMaterialNoDisponible()
    // - devolverMaterial_ok_cambiaADisponible()
    //
    // Requisito: usar mocks de repositorios y verify(...)

