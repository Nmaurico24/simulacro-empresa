package com.frc.isi.empresa.repository.context;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

/**
 * Clase Singleton para gestionar el contexto de persistencia (EntityManager).
 * Garantiza que solo exista una instancia de EntityManagerFactory para la aplicación.
 */
public class EmpresaDbContext {

    private static EmpresaDbContext instance = null;
    private final EntityManager manager;
    private final EntityManagerFactory emf; // Almacenamos la fábrica para poder cerrarla

    /**
     * Constructor privado para forzar el patrón Singleton.
     * Inicializa la EntityManagerFactory y el EntityManager.
     */
    private EmpresaDbContext() {
        // CORRECCIÓN: Usar el nombre de la unidad de persistencia definido en persistence.xml: "empresa-pu"
        emf = Persistence.createEntityManagerFactory("empresa-pu");
        manager = emf.createEntityManager();
    }

    /**
     * Obtiene la única instancia de EmpresaDbContext.
     * @return La instancia Singleton de EmpresaDbContext.
     */
    public static EmpresaDbContext getInstance() {
        if (instance == null) {
            instance = new EmpresaDbContext();
        }
        return instance;
    }

    /**
     * Devuelve el EntityManager.
     * @return El EntityManager para realizar operaciones CRUD.
     */
    public EntityManager getEntityManager() {
        return manager;
    }

    /**
     * Cierra el EntityManager y el EntityManagerFactory.
     * Esto debería ser llamado una vez que la aplicación va a terminar
     * para liberar los recursos de la base de datos (H2 en memoria).
     */
    public void close() {
        if (manager != null && manager.isOpen()) {
            manager.close();
        }
        if (emf != null && emf.isOpen()) {
            emf.close();
        }
        System.out.println("Contexto de persistencia cerrado.");
    }
}