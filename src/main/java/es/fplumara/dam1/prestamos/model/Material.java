package es.fplumara.dam1.prestamos.model;

import java.util.HashSet;
import java.util.Set;

public abstract class Material implements Identificable {

        private String id;
        private String nombre;
        private EstdoMaterial estado;
        private Set<String> etiquetas = new HashSet<>();

        public Material(String id, String nombre, EstdoMaterial estado, Set<String> etiquetas) {
            this.id = id;
            this.nombre=nombre;
            this.estado=estado;
            if (etiquetas != null) {
                this.etiquetas.addAll(etiquetas);
            }
        }

        public abstract String getTipo();

        @Override
        public String getId() {
            return id;
        }

        public String getNombre() {
            return nombre;
        }

        public EstdoMaterial getEstado() {
            return estado;
        }

        public void setEstado(EstdoMaterial estado) {
            this.estado = estado;
        }

        public Set<String> getEtiquetas() {
            return etiquetas;
        }
    }

