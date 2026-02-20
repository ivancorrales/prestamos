package es.fplumara.dam1.prestamos.repository;

import java.util.List;
import java.util.Optional;

public interface Repository <T>{
    void save (T elemento);
    List<T> listAll();
    void delete (String id);
    Optional<T> findById(String id);
}
