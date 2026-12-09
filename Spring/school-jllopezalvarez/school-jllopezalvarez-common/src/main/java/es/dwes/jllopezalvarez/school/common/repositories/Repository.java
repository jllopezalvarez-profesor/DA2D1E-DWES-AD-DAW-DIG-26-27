package es.dwes.jllopezalvarez.school.common.repositories;

import java.util.List;
import java.util.Optional;

public interface Repository<TId, T>  {
    List<T> findAll();
    T save(T element);
    Optional<T> findById(TId id);
    boolean deleteById(TId id);
}
