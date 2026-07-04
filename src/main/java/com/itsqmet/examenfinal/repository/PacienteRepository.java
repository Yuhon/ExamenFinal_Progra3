package com.itsqmet.examenfinal.repository;

import com.itsqmet.examenfinal.model.Paciente;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PacienteRepository extends JpaRepository<Paciente, Long> {

    List<Paciente> findByNombreContainingIgnoreCase(String nombre);

}
