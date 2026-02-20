package es.fplumara.dam1.prestamos.model;

import es.fplumara.dam1.prestamos.repository.BaseRepository;
import es.fplumara.dam1.prestamos.repository.Repository;

import java.time.LocalDate;

public class Prestamo extends BaseRepository implements Identificable, Repository {
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    private String id;
    private String idMaterial;
    private String profesor;
    private LocalDate fecha;

}
