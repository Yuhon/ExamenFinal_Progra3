package com.itsqmet.examenfinal.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

import java.util.List;

@Entity
@Table(name = "pacientes")
@Data
public class Paciente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El campo nombre no puede estar vacio")
    private String nombre;

    @NotBlank(message = "El campo apellido no puede estar vacio")
    private String apellido;

    @NotBlank(message = "El campo cedula no puede estar vacio")
    @Pattern(regexp = "\\d{10}", message = "La cedula debe tenr 10 dígitos")
    private String cedula;

    @NotBlank(message = "El campo telefono no puede estar vacio")
    @Pattern(regexp = "\\d{10}", message = "El telefono debe tenr 10 dígitos")
    private String telefono;

    //////////////////////

    @ManyToMany(mappedBy = "pacientes")
    @JsonIgnoreProperties("pacientes")
    private List<Consulta> consultas;


}
