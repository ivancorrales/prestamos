package es.fplumara.dam1.prestamos.service;

import es.fplumara.dam1.prestamos.exception.DuplicadoException;
import es.fplumara.dam1.prestamos.exception.MaterialNoDisponibleException;
import es.fplumara.dam1.prestamos.exception.NoEncontradoException;
import es.fplumara.dam1.prestamos.model.EstadoMaterial;
import es.fplumara.dam1.prestamos.model.Material;
import es.fplumara.dam1.prestamos.repository.MaterialRepositoryImpl;
import es.fplumara.dam1.prestamos.repository.BaseRepository;

import java.util.List;

public class MaterialService {

        private final BaseRepository<Material> repository;

        public MaterialService(BaseRepository<Material> repository) {
            this.repository = repository;
        }

        public void registrarMaterial(Material m) {//registrarMaterial!!!

            if (m == null || m.getId() == null || m.getId().isBlank())// can not register null or material without ID
                throw new IllegalArgumentException();
            if (repository.findById(m.getId()).isPresent()) //check if we already have any material with the same id, if yes throws
                throw new DuplicadoException("Duplicado");

            repository.save(m);
        }

        public void darDeBaja(String id) {

            Material material = repository.findById(id)
                    .orElseThrow(() -> new NoEncontradoException("No existe"));

            if (material.getEstado() == EstadoMaterial.BAJA)
                throw new MaterialNoDisponibleException("Ya en baja");

            material.setEstado(EstadoMaterial.BAJA);
            repository.save(material);
        }

        public List<Material> listar() {
            return repository.listAll();
        }
    }


