package com.frc.isi.empresa.repository;


import java.util.Set;
import java.util.stream.Stream;

import com.frc.isi.empresa.repository.context.EmpresaDbContext;

import jakarta.persistence.EntityManager;

public abstract class Repository<T, ID> {

    protected EntityManager manager;

    public Repository() {
        manager = EmpresaDbContext.getInstance().getEntityManager();
    }

    public void create(T entity) {
        var transaction = this.manager.getTransaction();
        transaction.begin();
        manager.persist(entity);
        transaction.commit();
    }

    public void update(T entity) {
        var transaction = this.manager.getTransaction();
        transaction.begin();
        manager.merge(entity);
        transaction.commit();
    }

    public T delete(ID id) {
        T entity = this.getById(id);
        if (entity != null) {
            var transaction = this.manager.getTransaction();
            transaction.begin();
            this.manager.remove(entity);
            transaction.commit();
            return entity;
        } else
            throw new IllegalArgumentException("No existe una entidad con el id ingresado");
    }

    public abstract T getById(ID id);

    public abstract Set<T> getAll();

    public abstract Stream<T> getAllStream();

    public abstract boolean existByNameOrDesciption(String value);

}
