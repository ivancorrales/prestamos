package es.fplumara.dam1.prestamos.service;

import es.fplumara.dam1.prestamos.exception.MaterialNoDisponibleException;
import es.fplumara.dam1.prestamos.exception.NoEncontradoException;
import es.fplumara.dam1.prestamos.model.EstadoMaterial;
import es.fplumara.dam1.prestamos.model.Material;
import es.fplumara.dam1.prestamos.model.Prestamo;
import es.fplumara.dam1.prestamos.repository.BaseRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public class PrestamoService {
    private final BaseRepository<Material> materialReposit;
    private final BaseRepository<Prestamo> prestamoReposit;

    public PrestamoService(BaseRepository<Material> materialReposit, BaseRepository<Prestamo> prestamoReposit ){
    this.materialReposit=materialReposit;
    this.prestamoReposit=prestamoReposit;
    }
    public void crearPrestamo(String idMaterial, String profesor, LocalDate fecha) {
        if (idMaterial == null || idMaterial.isBlank() || profesor == null || profesor.isBlank() || fecha == null) {
            throw new IllegalArgumentException("Ivalid parameters");
        }
        Material m = materialReposit.findById(idMaterial)
                .orElseThrow(() -> new NoEncontradoException("can not find the material"));

        if (m.getEstado() != EstadoMaterial.DISPONIBLE) {
            throw new MaterialNoDisponibleException("Material no disponible para prestamo");
        }
        m.setEstado(EstadoMaterial.PRESTADO);
        materialReposit.save(m);
        Prestamo p = new Prestamo(UUID.randomUUID().toString(), idMaterial, profesor, fecha);
        prestamoReposit.save(p);
    }
    public void devolverMaterial(String idMaterial) {
        Material m = materialReposit.findById(idMaterial)
                .orElseThrow(() -> new NoEncontradoException("can not find -material"));
        if (m.getEstado() != EstadoMaterial.PRESTADO) {
            throw new MaterialNoDisponibleException("Material is not prestado");
        }
        m.setEstado(EstadoMaterial.DISPONIBLE);
        materialReposit.save(m);
    }
    public List<Prestamo> listarPrestamos() {
        return prestamoReposit.listAll();
    }
}


