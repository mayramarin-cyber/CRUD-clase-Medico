package com.example.crud.clase.ServiceImpl;

import java.util.Optional;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

import com.example.crud.clase.Dao.EspecialidadDao;
import com.example.crud.clase.Entity.Especialidad;
import com.example.crud.clase.Service.EspecialidadService;

import java.util.List;

@Service

public class EspecialidadServiceImpl implements EspecialidadService {

    @Autowired
    private EspecialidadDao especialidadDao;

    @Override
    public List<Especialidad> listar() {
        return especialidadDao.findAll();
    }

    @Override
    public Especialidad obtenerPorId(Integer id) {
        Optional<Especialidad> optional = especialidadDao.findById(id);
        return optional.orElse(null);
    }

    @Override
    public Especialidad guardar(Especialidad especialidad) {
        return especialidadDao.save(especialidad);
    }

    @Override
    public void eliminar(Integer id) {
        especialidadDao.deleteById(id);
    }
}
