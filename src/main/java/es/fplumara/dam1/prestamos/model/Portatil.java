package es.fplumara.dam1.prestamos.model;

public class Portatil extends Material{

    Integer ram;

    public Portatil(String id, String nombre, EstadoMaterial estado, Integer ram) {
        super(id, nombre, estado);
        this.ram = ram;
    }

    public Integer getRam() {
        return ram;
    }

    public void setRam(Integer ram) {
        this.ram = ram;
    }

}