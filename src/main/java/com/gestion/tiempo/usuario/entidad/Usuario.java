package com.gestion.tiempo.usuario.entidad;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Entity
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;
    private String numeroCelular;
    private String correoElectronico;
    private LocalDate fechaCumpleanos;
    private LocalDate  fechaInicioApp;
    private int edad;

    private String nombreUsuario;
    private String contrasena;
    private boolean usuarioActivo;

}
