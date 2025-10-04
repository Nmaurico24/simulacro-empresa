package com.frc.isi.empresa.app;

import java.io.IOException;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.stream.Collectors;

import com.frc.isi.empresa.entities.Empleado;
import com.frc.isi.empresa.menu.ApplicationContext;
import com.frc.isi.empresa.services.DepartamentoService;
import com.frc.isi.empresa.services.EmpleadoService;

public class Acciones {
    // public void nombreMetodo(ApplicationContext context) cada metodo de esta
    // clase la firma debe ser esta


    public void importarEmpleados(ApplicationContext context) {
        var pathToImport = (URL) context.get("path");

        try (var paths = Files.walk(Paths.get(pathToImport.toURI()))) {
            var csvFiles = paths
                    .filter(Files::isRegularFile)
                    .filter(path -> path.toString().endsWith(".csv"))
                    .map(path -> path.toFile())
                    .toList();

            csvFiles.stream()
                    .filter(f -> f.getName()
                            .contains("empleados"))
                    .findFirst()
                    .ifPresentOrElse(f -> {
                        var service = context.getService(EmpleadoService.class);
                        try {
                            service.bulkInsert(f);
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                    },
                            () -> new IllegalArgumentException("Archivo inexistente"));

        } catch (IOException | URISyntaxException e) {

            e.printStackTrace();
        }

    }
    public void informeEmpleadosPorPuesto(ApplicationContext ctx) {
        Scanner lector = (Scanner) ctx.get("lector");
        System.out.print("Ingrese el nombre del Puesto que desea buscar: ");
        var nombrePuesto = lector.nextLine();

        try {
            var service = ctx.getService(EmpleadoService.class);
            List<Empleado> resultados = service.getEmpleadoByNombrePuesto(nombrePuesto);

            if (resultados.isEmpty()) {
                System.out.printf("\n*** No se encontraron empleados para el puesto: '%s'. ***\n", nombrePuesto);
                return;
            }

            // Generación del informe
            StringBuilder informe = new StringBuilder();
            informe.append(String.format("\nListado de Empleados del Puesto: %s\n", nombrePuesto));
            informe.append("=".repeat(100)).append("\n");
            informe.append(String.format("| %-25s | %-4s | %-15s | %-20s | %-10s |\n", 
                                          "Nombre", "Edad", "Salario", "Departamento", "Empleado Fijo"));
            informe.append("=".repeat(100)).append("\n");

            for (Empleado e : resultados) {
                String fijo = e.isEmpleadoFijo() ? "SI" : "NO";
                String departamentoNombre = e.getDepartamento() != null ? e.getDepartamento().getNombre() : "N/A";

                informe.append(String.format("| %-25s | %-4d | %,15.2f | %-20s | %-10s |\n",
                                              e.getNombre(), 
                                              e.getEdad(),
                                              e.getSalario(),
                                              departamentoNombre,
                                              fijo));
            }

            informe.append("=".repeat(100)).append("\n");
            informe.append(String.format("Total de empleados en el puesto '%s': %d\n", nombrePuesto, resultados.size()));

            System.out.println(informe);

        } catch (IllegalArgumentException e) {
            // Captura si el puesto no existe (según la lógica de EmpleadoService)
            System.err.printf("\nError en la búsqueda: %s\n", e.getLocalizedMessage());
        } catch (Exception e) {
            System.err.printf("\nOcurrió un error inesperado: %s\n", e.getLocalizedMessage());
        }
    }
}
