package com.gestion.tiempo.usuario.DTO;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;

import java.time.LocalDate;
import java.util.Date;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class UsuarioDTO {
    private Long id;
    private String nombre;
    private String numeroCelular;
    private String correoElectronico;
    private String nombreUsuario;
    private boolean usuarioActivo;
    private LocalDate fechaCumpleanos;
    private String contrasena;
}
