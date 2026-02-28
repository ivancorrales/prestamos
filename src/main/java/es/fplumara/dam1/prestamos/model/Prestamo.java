package es.fplumara.dam1.prestamos.model;

import java.time.LocalDate;

public class Prestamo  implements Identificable{

    String id;
    String idMaterial;
    String idAlumno;
    LocalDate fechaPrestamo;

    public Prestamo(String id, LocalDate fechaPrestamo, String idAlumno, String idMaterial){
        this.id = id;
        this.fechaPrestamo = fechaPrestamo;
        this.idAlumno = idAlumno;
        this.idMaterial = idMaterial;
    }

    @Override
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getIdMaterial() {
        return idMaterial;
    }

    public void setIdMaterial(String idMaterial) {
        this.idMaterial = idMaterial;
    }

    public String getIdAlumno() {
        return idAlumno;
    }

    public void setIdAlumno(String idAlumno) {
        this.idAlumno = idAlumno;
    }

    public LocalDate getFechaPrestamo() {
        return fechaPrestamo;
    }

    public void setFechaPrestamo(LocalDate fechaPrestamo) {
        this.fechaPrestamo = fechaPrestamo;
    }
}