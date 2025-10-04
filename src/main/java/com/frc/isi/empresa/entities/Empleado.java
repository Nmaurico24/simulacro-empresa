package com.frc.isi.empresa.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

/**
 * Entidad principal que representa a un empleado de la empresa.
 * Mapea a la tabla 'empleado' y contiene lógica de negocio específica.
 */
@Entity
@Table(name = "empleado")
@Data // Genera getters, setters, toString, equals y hashCode
@NoArgsConstructor // Constructor sin argumentos (requerido por JPA)
@AllArgsConstructor // Constructor con todos los argumentos
public class Empleado {

    // --- Atributos básicos ---

    /**
     * Clave primaria de la entidad. Mapea a la columna 'id'.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    /**
     * Nombre completo del empleado.
     */
    @Column(name = "nombre", nullable = false, length = 100)
    private String nombre;

    /**
     * Edad del empleado.
     */
    @Column(name = "edad", nullable = false)
    private int edad;

    /**
     * Fecha en que el empleado ingresó a la empresa.
     * Mapea a la columna 'fecha_ingreso'.
     */
    @Column(name = "fecha_ingreso", nullable = false)
    private LocalDate fechaIngreso;

    /**
     * Salario base (original) del empleado.
     */
    @Column(name = "salario", nullable = false)
    private double salario;

    /**
     * Indica si el empleado es fijo (true) o no (false). Mapea a la columna 'empleado_fijo'.
     */
    @Column(name = "empleado_fijo", nullable = false)
    private boolean empleadoFijo;

    // --- Relaciones de Entidad ---

    /**
     * Relación Many-to-One con Departamento. Muchos empleados pueden estar en un departamento.
     * Mapea la llave foránea 'departamento_id'.
     * FetchType.EAGER: Carga el departamento inmediatamente con el empleado.
     */
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "departamento_id", foreignKey = @ForeignKey(name = "fk_departamento"))
    private Departamento departamento;

    /**
     * Relación Many-to-One con Puesto. Muchos empleados pueden tener el mismo puesto.
     * Mapea la llave foránea 'puesto_id'.
     */
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "puesto_id", foreignKey = @ForeignKey(name = "fk_puesto"))
    private Puesto puesto;

    // --- Lógica de Negocio ---

    /**
     * Calcula el salario final del empleado.
     * Devuelve el salario original o el salario con un 8% adicional si el empleado es fijo.
     * @return Salario final calculado.
     */
    public double calcularSalarioFinal() {
        if (this.empleadoFijo) {
            // Aplica un incremento del 8%
            return this.salario * 1.08;
        } else {
            // Devuelve el salario original
            return this.salario;
        }
    }
}