package com.frc.isi.empresa.repository;

import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import com.frc.isi.empresa.entities.Empleado;

import jakarta.persistence.NoResultException;
import jakarta.persistence.TypedQuery;

/**
 * Repositorio específico para la entidad Empleado, extiende el Repositorio genérico.
 * Implementa métodos de consulta y manejo para Empleado.
 */
public class EmpleadoRepository extends Repository<Empleado, Integer> {

    // El constructor llama al constructor de la clase padre (Repository)
    // para inicializar el EntityManager
    public EmpleadoRepository() {
        super();
    }

    /**
     * Busca un Empleado por su clave primaria (ID).
     * @param id La clave primaria del empleado.
     * @return El objeto Empleado si existe, o null si no se encuentra.
     */
    @Override
    public Empleado getById(Integer id) {
        // Usa el método find() del EntityManager que es ideal para buscar por ID.
        return manager.find(Empleado.class, id);
    }

    /**
     * Obtiene todos los Empleados existentes en la base de datos.
     * @return Un Set (conjunto) de todos los objetos Empleado.
     */
    @Override
    public Set<Empleado> getAll() {
        // Ejecuta una consulta JPQL simple para seleccionar todos los empleados.
        TypedQuery<Empleado> query = manager.createQuery("SELECT e FROM Empleado e", Empleado.class);
        return query.getResultStream().collect(Collectors.toSet());
    }

    /**
     * Obtiene un Stream de todos los Empleados.
     * @return Un Stream de objetos Empleado.
     */
    @Override
    public Stream<Empleado> getAllStream() {
        TypedQuery<Empleado> query = manager.createQuery("SELECT e FROM Empleado e", Empleado.class);
        return query.getResultStream();
    }

    /**
     * Verifica si existe un empleado por su nombre (o descripción, aunque aquí solo usamos el nombre).
     * Nota: En un sistema real, un empleado se identifica mejor por ID o algún código.
     * @param nombre El nombre del empleado a buscar.
     * @return true si existe un empleado con ese nombre, false en caso contrario.
     */
    @Override
    public boolean existByNameOrDesciption(String nombre) {
        try {
            // Consulta JPQL para contar empleados con el nombre específico.
            TypedQuery<Long> query = manager.createQuery(
                    "SELECT COUNT(e) FROM Empleado e WHERE e.nombre = :nombre", Long.class);
            query.setParameter("nombre", nombre);
            return query.getSingleResult() > 0;
        } catch (NoResultException e) {
            return false;
        }
    }
}