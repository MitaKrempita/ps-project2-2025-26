package org.raf.mappers;

public interface MapperFactory<T, D> {
    T toEntity(D dto);

    D toDto(T entity);

    Class<T> getEntityType();
}
