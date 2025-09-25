package edu.ccrm.interfaces;

import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public interface Searchable<T> {
    Collection<T> all();

    default List<T> search(Predicate<T> predicate) {
        Objects.requireNonNull(predicate);
        return all().stream().filter(predicate).collect(Collectors.toList());
    }
}


