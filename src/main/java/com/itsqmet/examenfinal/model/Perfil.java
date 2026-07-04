package com.itsqmet.examenfinal.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Entity
@Table(name = "perfiles")
@Data
public class Perfil {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El campo telefono no puede estar vacio")
    @Pattern(regexp = "\\d{10}", message = "El telefono debe tenr 10 dígitos")
    private String telefono;

    @NotBlank(message = "El campo correo no puede estar vacio")
    @Email(message = "El correo tiene un formato incorrecto")
    @Column(unique = true, nullable = false)
    private String correo;

    @NotBlank(message = "El campo especialidad no puede estar vacio")
    @Column(nullable = false)
    private String especialidad;

    //////////////////////

    @OneToOne(mappedBy = "perfil")
    @JsonManagedReference("medico-perfil")
    private Medico medico;


}
