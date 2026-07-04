package com.itsqmet.examenfinal.service;

import com.itsqmet.examenfinal.model.Perfil;
import com.itsqmet.examenfinal.repository.PerfilRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PerfilService {

    @Autowired
    private PerfilRepository perfilRepository;

    public List<Perfil> obtenerTodo(){
        return perfilRepository.findAll();
    }

    public Optional<Perfil> buscarporId(Long id){
        return perfilRepository.findById(id);
    }

    public Perfil crearPerfil (Perfil perfil){
        return perfilRepository.save(perfil);
    }

    public boolean eliminar(Long id){
        if (perfilRepository.existsById(id)){
            perfilRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public Optional<Perfil> actualizar(Long id, Perfil perfilActualizado){
        return perfilRepository.findById(id).map(perfil -> {
            perfil.setTelefono(perfilActualizado.getTelefono());
            perfil.setCorreo(perfilActualizado.getCorreo());
            perfil.setEspecialidad(perfilActualizado.getEspecialidad());
            perfil.setMedico(perfilActualizado.getMedico());
            return perfilRepository.save(perfil);
        });
    }


}
