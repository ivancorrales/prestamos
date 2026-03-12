package es.fplumara.dam1.prestamos.repository;

import es.fplumara.dam1.prestamos.model.Identificable;

import java.util.HashMap;
import java.util.Map;

public class BaseRepository <T extends Identificable> {
    private Map<String, T> datos= new HashMap<>();
}
