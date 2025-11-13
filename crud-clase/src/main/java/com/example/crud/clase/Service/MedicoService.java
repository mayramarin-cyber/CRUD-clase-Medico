package com.example.crud.clase.Service;

import java.util.List;

import com.example.crud.clase.Entity.Medico;

public interface MedicoService {
    List<Medico> listar();
    Medico obtenerPorId(Integer id);
    Medico guardar(Medico m);
    void eliminar(Integer id);
}
