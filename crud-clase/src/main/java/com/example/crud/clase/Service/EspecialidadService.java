package com.example.crud.clase.Service;

import java.util.List;

import com.example.crud.clase.Entity.Especialidad;

public interface EspecialidadService {
    List<Especialidad> listar();
    Especialidad obtenerPorId(Integer id);
    Especialidad guardar(Especialidad e);
    void eliminar(Integer id);
}