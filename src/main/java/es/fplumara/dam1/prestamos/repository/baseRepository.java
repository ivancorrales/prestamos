package es.fplumara.dam1.prestamos.repository;

import es.fplumara.dam1.prestamos.model.Identificable;

import java.util.*;

public class baseRepository {

    public class BaseRepository<T extends Identificable> implements Repository<T> {

        protected Map<String, T> data = new HashMap<>();

        @Override
        public void save(T t) {
            data.put(t.getId(), t);
        }

        @Override
        public Optional<T> findById(String id) {
            return Optional.ofNullable(data.get(id));
        }

        @Override
        public List<T> listall() {
            return List.of();
        }

        @Override
        public List<T> listAll() {
            return new ArrayList<>(data.values());
        }

        @Override
        public void delete(String id) {
            data.remove(id);
        }
    }
}

