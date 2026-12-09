package es.dwes.jllopezalvarez.school.common.repositories;

import es.dwes.jllopezalvarez.school.common.entities.Entity;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;


public class RepositoryImpl<TId, T extends Entity<TId>> implements Repository<TId, T> {

    Map<TId, T> data = new HashMap<>();

    @Override
    public List<T> findAll() {
        return List.copyOf(data.values());
    }

    @Override
    public T save(T element) {
        data.put(element.getId(), element);
        return element;
    }

    @Override
    public Optional<T> findById(TId id) {
        return Optional.ofNullable(data.get(id));
    }

    @Override
    public boolean deleteById(TId id) {
        if (!data.containsKey(id))
            return false;
        data.remove(id);
        return true;
    }
}
