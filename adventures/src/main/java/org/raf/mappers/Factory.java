package org.raf.mappers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class Factory {

    private final Map<Class<?>, MapperFactory<?, ?>> mappers = new HashMap<>();

    @Autowired
    public Factory(List<MapperFactory<?, ?>> allMappers) {
        for (MapperFactory<?, ?> mapper : allMappers) {
            mappers.put(mapper.getEntityType(), mapper);
        }
    }

    @SuppressWarnings("unchecked")
    public <T, D> MapperFactory<T, D> getMapper(Class<T> entityClass) {
        MapperFactory<T, D> mapper = (MapperFactory<T, D>) mappers.get(entityClass);
        if (mapper == null) {
            throw new RuntimeException("Nije pronađen maper za klasu: " + entityClass.getSimpleName());
        }
        return mapper;
    }
}
