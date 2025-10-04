package com.frc.isi.empresa.services;

import java.util.HashMap;
import java.util.Map;

import com.frc.isi.empresa.entities.Departamento;
import com.frc.isi.empresa.repository.DepartamentoRepository;
import com.frc.isi.empresa.services.interfaces.ILookUpOrPresistService;;



public class DepartamentoService implements ILookUpOrPresistService<Departamento> {

    private final DepartamentoRepository departamentoRepository;
    private final Map<String, Departamento> departamentos;

    public DepartamentoService() {
        departamentoRepository = new DepartamentoRepository();
        departamentos = new HashMap<>();
    }

    @Override
    public Departamento getOrCreate(String nombre) {
        return this.departamentos.computeIfAbsent(nombre, nom -> {
            Departamento departamento = new Departamento();
            departamento.setNombre(nom);
            departamentoRepository.create(departamento);
            return departamento;
        });
    }

}
