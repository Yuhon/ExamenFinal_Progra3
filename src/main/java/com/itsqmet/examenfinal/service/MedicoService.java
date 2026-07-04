package com.itsqmet.examenfinal.service;

import com.itsqmet.examenfinal.model.Medico;
import com.itsqmet.examenfinal.repository.MedicoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MedicoService {

    @Autowired
    private MedicoRepository medicoRepository;

    public List<Medico> obtenerTodo(){
        return medicoRepository.findAll();
    }

    public Optional<Medico> buscarporId(Long id){
        return medicoRepository.findById(id);
    }

    public Medico crearMedico (Medico medico){
        return medicoRepository.save(medico);
    }

    public boolean eliminar(Long id){
        if (medicoRepository.existsById(id)){
            medicoRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public Optional<Medico> actualizar(Long id, Medico medicoActualizado){
        return medicoRepository.findById(id).map(medico -> {
            medico.setNombre(medicoActualizado.getNombre());
            medico.setApellido(medicoActualizado.getApellido());
            medico.setPerfil(medicoActualizado.getPerfil());
            medico.setConsulta(medicoActualizado.getConsulta());
            return medicoRepository.save(medico);
        });
    }

    ////////////////

    public List<Medico> buscarPorEspecialidad(String especialidad){
        return medicoRepository.findByPerfilEspecialidad(especialidad);
    }


}
