package com.example.crud.clase.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

import com.example.crud.clase.Entity.Especialidad;
import com.example.crud.clase.Service.EspecialidadService;

@RestController
@RequestMapping("/api/especialidades")
@CrossOrigin(origins = "http://localhost:4200") // permite que el frontend se conecte desde cualquier origen

public class EspecialidadController {

    @Autowired
    private EspecialidadService especialidadService;

    //  Listar todas las especialidades
    @GetMapping
    public List<Especialidad> listar() {
        return especialidadService.listar();
    }

    //  Obtener especialidad por ID
    @GetMapping("/{id}")
    public Especialidad obtenerPorId(@PathVariable Integer id) {
        return especialidadService.obtenerPorId(id);
    }

    //  Crear nueva especialidad
    @PostMapping
    public Especialidad guardar(@RequestBody Especialidad especialidad) {
        return especialidadService.guardar(especialidad);
    }
    
   // Actualizar especialidad existente
    @PutMapping("/{id}")
    public Especialidad actualizar(@PathVariable Integer id, @RequestBody Especialidad especialidad) {
        especialidad.setId(id);
        return especialidadService.guardar(especialidad);
    }

    //  Eliminar especialidad
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        especialidadService.eliminar(id);
    }
}
