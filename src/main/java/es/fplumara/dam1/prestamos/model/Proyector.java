package es.fplumara.dam1.prestamos.model;

public class Proyector extends Material{

    Integer lumenes;

    public Proyector(String id, String nombre, EstadoMaterial estado, Integer lumenes) {
        super(id, nombre, estado);
        this.lumenes = lumenes;
    }

    public Integer getLumenes() {
        return lumenes;
    }

    public void setLumenes(Integer lumenes) {
        this.lumenes = lumenes;
    }

}