package es.fplumara.dam1.prestamos.model;

import java.util.Set;

public class proyecto extends Material{

    private int lumens;
    public proyecto(String id, String nombre, EstdoMaterial estado, int lumens, Set<String> etiquetas) {
        super(id, nombre, estado, etiquetas);
       this.lumens=lumens;
    }
    @Override
    public String getTipo() {
        return "Proyecto";

    }
    public int getLumens(){
        return lumens;
    }
}
