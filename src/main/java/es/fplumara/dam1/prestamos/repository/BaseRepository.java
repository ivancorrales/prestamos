package es.fplumara.dam1.prestamos.repository;

import es.fplumara.dam1.prestamos.model.Identificable;

import java.util.*;

public class BaseRepository <T extends Identificable> implements  Repository{
     Map<String,T> datos;

    @Override
    public void save(Object elemento) {

        return ;
    }

    @Override
    public List listAll() {
     List<T> resultado = new ArrayList<>();
      for(T lista : datos.values()){
          resultado.add((lista));
      }
        return resultado;
    }

    @Override
    public void delete(String id) {
        datos.remove(id);

    }

    @Override
    public Optional<T> findById(String id) {
        return Optional.ofNullable(datos.get(id));
    }
}