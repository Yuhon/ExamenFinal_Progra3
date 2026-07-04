package com.itsqmet.examenfinal.repository;

import com.itsqmet.examenfinal.model.Medico;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MedicoRepository extends JpaRepository<Medico, Long> {

    List<Medico> findByPerfilEspecialidad(String especialidad);
}
