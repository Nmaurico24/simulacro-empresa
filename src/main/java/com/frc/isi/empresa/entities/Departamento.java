package com.frc.isi.empresa.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Entidad que representa la tabla 'departamento' en la base de datos.
 * Utiliza anotaciones de Lombok para generar automáticamente getters, setters, 
 * equals, hashCode y toString.
 */
@Entity
@Table(name = "departamento")
@Data // Genera getters, setters, toString, equals y hashCode
@NoArgsConstructor // Constructor sin argumentos (requerido por JPA)
@AllArgsConstructor // Constructor con todos los argumentos
public class Departamento {

    /**
     * Clave primaria de la entidad. Mapea a la columna 'id' de la tabla 'departamento'.
     * Utiliza la estrategia de generación de identidad (AUTO_INCREMENT) para la DB H2.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    /**
     * Nombre del departamento. Mapea a la columna 'nombre'.
     */
    @Column(name = "nombre", nullable = false, length = 100)
    private String nombre;

    // Nota: Lombok (@Data) se encarga de generar los constructores y métodos de acceso.
}
