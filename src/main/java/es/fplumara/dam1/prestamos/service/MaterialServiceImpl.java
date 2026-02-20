package es.fplumara.dam1.prestamos.service;

import es.fplumara.dam1.prestamos.exception.DuplicadoException;
import es.fplumara.dam1.prestamos.exception.NoEncontradoException;
import es.fplumara.dam1.prestamos.model.Identificable;
import es.fplumara.dam1.prestamos.model.Material;
import es.fplumara.dam1.prestamos.repository.BaseRepository;
import es.fplumara.dam1.prestamos.repository.Repository;

import java.util.List;
import java.util.Optional;

public class MaterialServiceImpl implements MaterialService {
    BaseRepository  materialRepository;

    public MaterialServiceImpl(Repository<Material> materialRepository) {
    }

    @Override
    public List<Material> registrarMaterial(Material m) {
        Optional<Material> material = materialRepository.findById(m.getId());
        if (material != null) {
            throw new DuplicadoException("No hay nada");
        }
        if (m.getId() == null || m.getId().isEmpty()) {
            throw new IllegalArgumentException("esta vacio");

        }
        return List.of();
    }

    @Override
    public void darDeBaja(String idMaterial) {
        Optional<Material> opt = materialRepository.findById(idMaterial);
        Material material1 = opt.get();
        if (material1 == null) {
            throw new NoEncontradoException("Error");
        }
    }


    @Override
    public List<Material> listar () {
        return materialRepository.listAll();
    }


}