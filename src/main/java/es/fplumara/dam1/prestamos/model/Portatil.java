package es.fplumara.dam1.prestamos.model;

import java.util.Set;

class Portatil extends Material {

    private int ramGB;

    public Portatil(String id, String nombre, EstdoMaterial estado, int ramGB, Set<String> etiquetas) {
        super(id, nombre, estado, etiquetas);
        this.ramGB = ramGB;
    }

    @Override
    public String getTipo() {
        return "PORTATIL";
    }

    public int getRamGB() {
        return ramGB;
    }
}
