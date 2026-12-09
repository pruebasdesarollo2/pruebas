package com.gestion.tiempo.usuario.DTO;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class UsuarioRegistro {
    private String nombre;
    private String numeroCelular;
    private String correoElectronico;
    private LocalDate fechaCumpleanos;

    private String nombreUsuario;
    private String contrasena;
}
