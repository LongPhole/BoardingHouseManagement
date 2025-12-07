package com.bhm.common.services;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface BaseService<E, D, ID> {
    
    D save(D dto);

    ID update(ID id, D dto);

    void delete(ID id);

    D findById(ID id);

    List<D> findAll();

    Page<D> findAll(Pageable pageable);
}

