package com.example.crud.clase.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

import com.example.crud.clase.Entity.Medico;
import com.example.crud.clase.Service.MedicoService;

@RestController
@RequestMapping("/api/medicos")
@CrossOrigin(origins = "http://localhost:4200")

public class MedicoController {

    @Autowired
    private MedicoService medicoService;

    // Listar todos los médicos
    @GetMapping
    public List<Medico> listar() {
        return medicoService.listar();
    }

    // Obtener médico por ID
    @GetMapping("/{id}")
    public Medico obtenerPorId(@PathVariable Integer id) {
        return medicoService.obtenerPorId(id);
    }

    // Crear nuevo médico
    @PostMapping
    public Medico guardar(@RequestBody Medico medico) {
        return medicoService.guardar(medico);
    }
     // Actualizar médico existente
    @PutMapping("/{id}")
    public Medico actualizar(@PathVariable Integer id, @RequestBody Medico medico) {
        medico.setId(id);
        return medicoService.guardar(medico);
    }
    // Eliminar médico
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        medicoService.eliminar(id);
    }
}