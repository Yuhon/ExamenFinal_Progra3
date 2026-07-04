package com.itsqmet.examenfinal.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Entity
@Table(name = "usuarios")
@Data
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El campo usuario no puede estar vacio")
    @Column(unique = true, nullable = false)
    private String usuario;

    @NotBlank(message = "El campo contraseña no puede estar vacio")
    @Size(min = 8, message = "La contraseña debe tener 8 o más caracteres")
    private String contrasena;

    @NotBlank(message = "El campo email no puede estar vacio")
    @Column(unique = true, nullable = false)
    private String email;

    @NotBlank(message = "El campo rol no puede estar vacio")
    @Column(nullable = false)
    private String rol;



}
