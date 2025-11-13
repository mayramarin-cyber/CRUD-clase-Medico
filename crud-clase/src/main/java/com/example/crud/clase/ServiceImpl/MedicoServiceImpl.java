package com.example.crud.clase.ServiceImpl;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.crud.clase.Dao.MedicoDao;
import com.example.crud.clase.Dao.EspecialidadDao;
import com.example.crud.clase.Entity.Medico;
import com.example.crud.clase.Entity.Especialidad;
import com.example.crud.clase.Service.MedicoService;

@Service
public class MedicoServiceImpl implements MedicoService {

    @Autowired
    private MedicoDao medicoDao;

    @Autowired
    private EspecialidadDao especialidadDao;

    @Override
    public List<Medico> listar() {
        return medicoDao.findAll();
    }

    @Override
    public Medico obtenerPorId(Integer id) {
        Optional<Medico> optional = medicoDao.findById(id);
        return optional.orElse(null);
    }

    @Override
    public Medico guardar(Medico medico) {
    	if (medico.getEspecialidad() != null && medico.getEspecialidad().getId() != null) {
            Especialidad especialidad = especialidadDao.findById(medico.getEspecialidad().getId()).orElse(null);
            medico.setEspecialidad(especialidad);
    	}       
        return medicoDao.save(medico);
    }
  
    @Override
    public void eliminar(Integer id) {
        medicoDao.deleteById(id);
    }
}
