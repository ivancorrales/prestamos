package es.fplumara.dam1.prestamos.model;

import java.util.HashSet;
import java.util.Set;
public abstract class Material implements Identificable {

        private String id;
        private String nombre;
        private static EstadoMaterial estado;   // will check in service
        private Set<String> etiquetas = new HashSet<>();

        public Material(String id, String nombre, EstadoMaterial estado, Set<String> etiquetas) {
            this.id = id;
            this.nombre = nombre;
            this.estado = estado;
            if (etiquetas != null) this.etiquetas.addAll(etiquetas);
        }
        public static EstadoMaterial getEstado() {
            return estado;
        }

        public void setEstado(EstadoMaterial estado) {
            this.estado = estado;
        }

        @Override
        public String getId() {
            return id;
        }

        public String getNombre() {
            return nombre;
        }

        public Set<String> getEtiquetas() {
            return etiquetas;
        }

        public abstract String getTipo();
    }


