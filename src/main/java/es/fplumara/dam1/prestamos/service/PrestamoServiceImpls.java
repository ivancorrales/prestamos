package es.fplumara.dam1.prestamos.service;

import es.fplumara.dam1.prestamos.exception.MaterialNoDisponibleException;
import es.fplumara.dam1.prestamos.exception.NoEncontradoException;
import es.fplumara.dam1.prestamos.model.EstadoMaterial;
import es.fplumara.dam1.prestamos.model.Material;
import es.fplumara.dam1.prestamos.model.Prestamo;
import es.fplumara.dam1.prestamos.repository.MaterialRepositoryImpl;
import es.fplumara.dam1.prestamos.repository.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class PrestamoServiceImpls implements PrestamoService {
    Repository<Material> materialRepository;
    Repository<Prestamo> prestamoRepository;

    public Prestamo crearPrestamo(String idMaterial, String profesor, LocalDate fecha) {
        if (idMaterial == null || idMaterial.isBlank()) {
            throw new IllegalArgumentException("Es nulo");
        }
        if (profesor == null || profesor.isBlank()) {
            throw new IllegalArgumentException("Es nulo");
        }
        if (fecha == null) {
            throw new IllegalArgumentException("Fecha nulo");
        }
        Optional<Material> opts = materialRepository.findById(idMaterial);
        if (opts.isEmpty()) {
            throw new NoEncontradoException("Material no disponible");

        }
        Material material = opts.get();
        if (!material.getEstado().equals(EstadoMaterial.DISPONIBLE)) {
            throw new MaterialNoDisponibleException("No esta Disponible");
        }
        String prestamoId = UUID.randomUUID().toString();
        Prestamo prestamo = new Prestamo();
        this.prestamoRepository.save(prestamo);
        material.setEstado(EstadoMaterial.PRESTADO);
        this.materialRepository.save(material);
         return prestamo;
    }

    @Override
    public void devolverMaterial(String idMaterial) {
        if (idMaterial == null || idMaterial.isBlank()){
            throw new IllegalArgumentException("Esta vacio");
        }
        Optional<Material> opts = materialRepository.findById(idMaterial);
        if (opts.isEmpty()){
            throw new NoEncontradoException("No existe el material");
        }
        Material material = opts.get();
        if (!material.getEstado().equals(EstadoMaterial.PRESTADO)){
            throw new MaterialNoDisponibleException("Esta Prestado");
        }
        material.setEstado(EstadoMaterial.DISPONIBLE);

    }

    @Override
    public List<Prestamo> listarPrestamos() {
        return prestamoRepository.listAll();
    }
}