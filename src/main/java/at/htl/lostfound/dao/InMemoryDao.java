package at.htl.lostfound.dao;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.TreeMap;

public class InMemoryDao<T extends Entity<T>> implements Dao<T> {

    private final TreeMap<Long, T> entities = new TreeMap<>();
    private long nextId = 1;

    @Override
    public synchronized List<T> findAll() {
        return new ArrayList<>(entities.values());
    }

    @Override
    public synchronized Optional<T> findById(long id) {
        return Optional.ofNullable(entities.get(id));
    }

    @Override
    public synchronized T insert(T entity) {
        T saved = entity.withId(nextId++);
        entities.put(saved.id(), saved);
        return saved;
    }

    @Override
    public synchronized Optional<T> update(T entity) {
        Long id = entity.id();
        if (id == null || !entities.containsKey(id)) {
            return Optional.empty();
        }
        entities.put(id, entity);
        return Optional.of(entity);
    }
}