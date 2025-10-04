package com.frc.isi.empresa.services;


import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import com.frc.isi.empresa.entities.Empleado;

import com.frc.isi.empresa.repository.EmpleadoRepository;

public class EmpleadoService {

    private final EmpleadoRepository empleadoRepository;
    private final PuestoService puestoService;
    private final DepartamentoService departamentoService;

    public EmpleadoService() {
        empleadoRepository = new EmpleadoRepository();
        puestoService = new PuestoService();
        departamentoService = new DepartamentoService();
    }

    public void bulkInsert(File fileToImport) throws IOException {
        Files.lines(Paths.get(fileToImport.toURI()))
                .skip(1)
                .forEach(linea -> {
                    Empleado empleado = procesarLinea(linea);
                    this.empleadoRepository.create(empleado);
                });

    }



    private Empleado procesarLinea(String linea) {
        String[] tokens = linea.split(",");
        Empleado empleado = new Empleado();

        //nombre,edad,fecha_ingreso,salario,empleado_fijo,departamento,puesto
        //  0     1           2         3        4             5         6

        empleado.setNombre(tokens[0]);
        empleado.setEdad(Integer.parseInt(tokens[1]));
        empleado.setFechaIngreso(LocalDate.parse(tokens[2]));
        empleado.setSalario(Double.parseDouble(tokens[3]));
        empleado.setEmpleadoFijo(tokens[4].equalsIgnoreCase("1"));

        String nombre = tokens[5];
        var departamento = departamentoService.getOrCreate(nombre);
        empleado.setDepartamento(departamento);


        nombre = tokens[6];
        var puesto = puestoService.getOrCreate(nombre);
        empleado.setPuesto(puesto);


        return empleado;
    }


    public List<Empleado> getEmpleadoByNombrePuesto(String puesto) {

        boolean existePuesto = puestoService.exsist(puesto);
        if (false == existePuesto)
            throw new IllegalArgumentException(
                    "Empleado::getEmpleadoByNombrePuesto -> No existe un puesto con el nombre" + puesto);

        return this.empleadoRepository.getAllStream()
                .filter(o -> o.getPuesto() != null && o.getPuesto().getNombre().equals(puesto))
                .collect(Collectors.toList());

    }
}
