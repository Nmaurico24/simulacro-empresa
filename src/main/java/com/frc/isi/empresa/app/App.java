package com.frc.isi.empresa.app;

import java.net.URL;

import com.frc.isi.empresa.menu.ApplicationContext;
import com.frc.isi.empresa.menu.ItemMenu;
import com.frc.isi.empresa.menu.Menu;
import com.frc.isi.empresa.services.EmpleadoService;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {

        var ctx = ApplicationContext.getInstance();
        Menu menu = new Menu();
        menu.setTitulo("Menu de Opciones para Empresa");

        Acciones acciones = new Acciones();

        URL folderPath = App.class.getResource("/files");
        ctx.put("path", folderPath);
        ctx.registerService(EmpleadoService.class, new EmpleadoService());

        // Las otras acciones van aqui
        menu.addOpcion(new ItemMenu(1, "Cargar Empleados", acciones::importarEmpleados));
        menu.addOpcion(new ItemMenu(2, "Generar infrome Empleados", acciones::informeEmpleadosPorPuesto));
        menu.addOpcion(new ItemMenu(0, "Salir", p -> System.exit(1)));

        menu.ejecutar(ctx);

    }
}
//informeEmpleadosPorPuesto
