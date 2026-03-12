package es.fplumara.dam1.prestamos.model;

import java.time.LocalDate;

public class Prestamo implements Identificable {
    private Integer id;
    private Integer idMaterial;
    private String profesor;
    private LocalDate fecha;
}