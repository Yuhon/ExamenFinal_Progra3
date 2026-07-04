package com.itsqmet.examenfinal.service;

import com.itsqmet.examenfinal.model.Consulta;
import com.itsqmet.examenfinal.repository.ConsultaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ConsultaService {

    @Autowired
    private ConsultaRepository consultaRepository;

    public List<Consulta> obtenerTodo(){
        return consultaRepository.findAll();
    }

    public Optional<Consulta> buscarporId(Long id){
        return consultaRepository.findById(id);
    }

    public Consulta crearConsulta (Consulta consulta){
        return consultaRepository.save(consulta);
    }

    public boolean eliminar(Long id){
        if (consultaRepository.existsById(id)){
            consultaRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public Optional<Consulta> actualizar(Long id, Consulta consultaActualizada){
        return consultaRepository.findById(id).map(consulta -> {
            consulta.setDescripcion(consultaActualizada.getDescripcion());
            consulta.setReceta(consultaActualizada.getReceta());
            consulta.setFecha(consultaActualizada.getFecha());
            consulta.setMedicos(consultaActualizada.getMedicos());
            consulta.setPacientes(consultaActualizada.getPacientes());
            return consultaRepository.save(consulta);
        });
    }


}
