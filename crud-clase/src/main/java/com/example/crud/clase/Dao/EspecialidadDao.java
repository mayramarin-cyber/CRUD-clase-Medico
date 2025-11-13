package com.example.crud.clase.Dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.crud.clase.Entity.Especialidad;

@Repository
public interface EspecialidadDao extends JpaRepository<Especialidad, Integer> {
}

