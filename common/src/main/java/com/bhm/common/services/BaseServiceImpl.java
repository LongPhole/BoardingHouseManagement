package com.bhm.common.services;

import com.bhm.common.entities.BaseEntity;
import com.bhm.common.exceptions.BaseException;
import com.bhm.common.mappers.GenericMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@RequiredArgsConstructor
public abstract class BaseServiceImpl<E extends BaseEntity, D, ID> implements BaseService<E, D, ID> {

    protected final JpaRepository<E, ID> repository;
    protected final GenericMapper<E, D> mapper;

    @Override
    @Transactional
    public D save(D dto) {
        E entity = mapper.toEntity(dto);
        return mapper.toDto(repository.save(entity));
    }

    @Override
    @Transactional
    public ID update(ID id, D dto) {
        E entity = repository.findById(id)
                .orElseThrow(() -> new BaseException("Entity not found", HttpStatus.NOT_FOUND));
        mapper.updateEntityFromDto(dto, entity);
        mapper.toDto(repository.save(entity));
        return id;
    }

    @Override
    @Transactional
    public void delete(ID id) {
        if (!repository.existsById(id)) {
            throw new BaseException("Entity not found", HttpStatus.NOT_FOUND);
        }
        repository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public D findById(ID id) {
        E entity = repository.findById(id)
                .orElseThrow(() -> new BaseException("Entity not found", HttpStatus.NOT_FOUND));
        return mapper.toDto(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public List<D> findAll() {
        return mapper.toDtoList(repository.findAll());
    }

    @Override
    @Transactional(readOnly = true)
    public Page<D> findAll(Pageable pageable) {
        return repository.findAll(pageable).map(mapper::toDto);
    }
}

