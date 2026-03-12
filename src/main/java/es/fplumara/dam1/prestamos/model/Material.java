package es.fplumara.dam1.prestamos.model;

import java.util.HashSet;
import java.util.Set;

public abstract class Material implements Identificable {
    private Set<String> etiquetas = new HashSet<>();
    public abstract Material getTipo();
}
