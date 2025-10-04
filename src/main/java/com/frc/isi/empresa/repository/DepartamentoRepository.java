package com.frc.isi.empresa.repository;

import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import com.frc.isi.empresa.entities.Departamento;

import jakarta.persistence.NoResultException;
import jakarta.persistence.TypedQuery;

/**
 * Repositorio específico para la entidad Departamento, extiende el Repositorio genérico.
 * Implementa métodos de consulta específicos para Departamento.
 */
public class DepartamentoRepository extends Repository<Departamento, Integer> {

    // El constructor llama al constructor de la clase padre (Repository)
    // para inicializar el EntityManager
    public DepartamentoRepository() {
        super();
    }

    /**
     * Busca un Departamento por su clave primaria (ID).
     * @param id La clave primaria del departamento.
     * @return El objeto Departamento si existe, o null si no se encuentra.
     */
    @Override
    public Departamento getById(Integer id) {
        // Usa el método find() del EntityManager que es ideal para buscar por ID.
        return manager.find(Departamento.class, id);
    }

    /**
     * Obtiene todos los Departamentos existentes en la base de datos.
     * @return Un Set (conjunto) de todos los objetos Departamento.
     */
    @Override
    public Set<Departamento> getAll() {
        // Ejecuta una consulta JPQL simple para seleccionar todos los departamentos.
        TypedQuery<Departamento> query = manager.createQuery("SELECT d FROM Departamento d", Departamento.class);
        return query.getResultStream().collect(Collectors.toSet());
    }

    /**
     * Obtiene un Stream de todos los Departamentos.
     * Útil para operaciones funcionales o cuando se espera un gran volumen de datos.
     * @return Un Stream de objetos Departamento.
     */
    @Override
    public Stream<Departamento> getAllStream() {
        TypedQuery<Departamento> query = manager.createQuery("SELECT d FROM Departamento d", Departamento.class);
        return query.getResultStream();
    }

    /**
     * Verifica si existe un departamento con el nombre dado.
     * @param nombre El nombre del departamento a buscar.
     * @return true si existe un departamento con ese nombre, false en caso contrario.
     */
    @Override
    public boolean existByNameOrDesciption(String nombre) {
        try {
            // Consulta JPQL para contar departamentos con el nombre específico.
            TypedQuery<Long> query = manager.createQuery(
                    "SELECT COUNT(d) FROM Departamento d WHERE d.nombre = :nombre", Long.class);
            query.setParameter("nombre", nombre);
            return query.getSingleResult() > 0;
        } catch (NoResultException e) {
            // Si no se encuentra un resultado (aunque COUNT debería devolver 0), retorna false.
            return false;
        }
    }
}