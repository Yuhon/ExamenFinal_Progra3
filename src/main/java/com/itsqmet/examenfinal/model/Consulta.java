package com.itsqmet.examenfinal.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "consultas")
@Data
public class Consulta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El campo descripcion no puede estar vacio")
    private String descripcion;

    @NotBlank(message = "El campo receta no puede estar vacio")
    private String receta;

    @NotBlank(message = "El campo fecha no puede estar vacio")
    private String fecha;

    /////////////////////////////

    @OneToMany(mappedBy = "consulta")
    @JsonManagedReference("medico-consulta")
    private List<Medico> medicos;

    @ManyToMany
    @JoinTable(
            name = "consulta_paciente",
            joinColumns = @JoinColumn(name = "consulta_id"),
            inverseJoinColumns = @JoinColumn(name = "paciente_id")
    )
    @JsonIgnoreProperties("consultas")
    private List<Paciente> pacientes = new ArrayList<>();

}
