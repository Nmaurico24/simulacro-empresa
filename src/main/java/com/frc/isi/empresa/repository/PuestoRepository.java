package com.frc.isi.empresa.repository;

import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import com.frc.isi.empresa.entities.Puesto;

import jakarta.persistence.NoResultException;
import jakarta.persistence.TypedQuery;

/**
 * Repositorio específico para la entidad Puesto, extiende el Repositorio genérico.
 * Implementa métodos de consulta específicos para Puesto.
 */
public class PuestoRepository extends Repository<Puesto, Integer> {

    // El constructor llama al constructor de la clase padre (Repository)
    // para inicializar el EntityManager
    public PuestoRepository() {
        super();
    }

    /**
     * Busca un Puesto por su clave primaria (ID).
     * @param id La clave primaria del puesto.
     * @return El objeto Puesto si existe, o null si no se encuentra.
     */
    @Override
    public Puesto getById(Integer id) {
        // Usa el método find() del EntityManager que es ideal para buscar por ID.
        return manager.find(Puesto.class, id);
    }

    /**
     * Obtiene todos los Puestos existentes en la base de datos.
     * @return Un Set (conjunto) de todos los objetos Puesto.
     */
    @Override
    public Set<Puesto> getAll() {
        // Ejecuta una consulta JPQL simple para seleccionar todos los puestos.
        TypedQuery<Puesto> query = manager.createQuery("SELECT p FROM Puesto p", Puesto.class);
        return query.getResultStream().collect(Collectors.toSet());
    }

    /**
     * Obtiene un Stream de todos los Puestos.
     * Útil para operaciones funcionales o cuando se espera un gran volumen de datos.
     * @return Un Stream de objetos Puesto.
     */
    @Override
    public Stream<Puesto> getAllStream() {
        TypedQuery<Puesto> query = manager.createQuery("SELECT p FROM Puesto p", Puesto.class);
        return query.getResultStream();
    }

    /**
     * Verifica si existe un puesto con el nombre dado.
     * @param nombre El nombre del puesto a buscar.
     * @return true si existe un puesto con ese nombre, false en caso contrario.
     */
    @Override
    public boolean existByNameOrDesciption(String nombre) {
        try {
            // Consulta JPQL para contar puestos con el nombre específico.
            TypedQuery<Long> query = manager.createQuery(
                    "SELECT COUNT(p) FROM Puesto p WHERE p.nombre = :nombre", Long.class);
            query.setParameter("nombre", nombre);
            return query.getSingleResult() > 0;
        } catch (NoResultException e) {
            // Si no se encuentra un resultado, retorna false.
            return false;
        }
    }
}