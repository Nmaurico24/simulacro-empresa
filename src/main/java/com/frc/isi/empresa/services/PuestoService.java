package com.frc.isi.empresa.services;

import java.util.HashMap;
import java.util.Map;

import com.frc.isi.empresa.entities.Puesto;
import com.frc.isi.empresa.repository.PuestoRepository;
import com.frc.isi.empresa.services.interfaces.ILookUpOrPresistService;

/**
 * Servicio para gestionar la entidad Puesto.
 * Implementa un patrón de caché (HashMap) para buscar o crear un Puesto,
 * evitando accesos repetidos a la base de datos para elementos fijos.
 */
public class PuestoService implements ILookUpOrPresistService<Puesto> {

    private final PuestoRepository puestoRepository;
    private final Map<String, Puesto> puestos;

    public PuestoService() {
        puestoRepository = new PuestoRepository();
        // Inicializa el caché
        puestos = new HashMap<>();
    }

    /**
     * Busca un Puesto por su nombre en el caché o la DB. Si no existe, lo crea y lo persiste.
     * @param nombre El nombre del puesto.
     * @return El objeto Puesto encontrado o recién creado.
     */
    @Override
    public Puesto getOrCreate(String nombre) {
        // computeIfAbsent: Si la clave (nombre) no está en el mapa, ejecuta la función de mapeo (lambda)
        // para crear el objeto, guardarlo en la DB y luego almacenarlo en el mapa.
        return this.puestos.computeIfAbsent(nombre, nom -> {
            Puesto puesto = new Puesto();
            puesto.setNombre(nom);
            
            // Persistir el nuevo puesto en la base de datos
            puestoRepository.create(puesto);
            
            return puesto;
        });
    }
    public boolean exsist(String puesto){
        return puestoRepository.existByNameOrDesciption(puesto);
    }

}