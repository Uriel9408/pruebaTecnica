package com.scotiabank.prueba.tecnica.util;

import java.util.List;

public interface EntityMapper<D,E> {

    public E toEntity(D dto);

    public  D toDto(E enity);

    public List<E> toEntity(List<D> dtoList);

    public List<D> toDto(List<E> entityList);
}