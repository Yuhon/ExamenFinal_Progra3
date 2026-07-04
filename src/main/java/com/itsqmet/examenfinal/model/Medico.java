package com.itsqmet.examenfinal.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Entity
@Table(name = "medicos")
@Data
public class Medico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El campo nombre no puede estar vacio")
    private String nombre;

    @NotBlank(message = "El campo apellido no puede estar vacio")
    private String apellido;

    ////////////////////////

    @OneToOne
    @JoinColumn(name = "perfil_id")
    @JsonBackReference("medico-perfil")
    private Perfil perfil;

    @ManyToOne
    @JoinColumn(name = "consulta_id")
    @JsonBackReference("medico-consulta")
    private Consulta consulta;

}
