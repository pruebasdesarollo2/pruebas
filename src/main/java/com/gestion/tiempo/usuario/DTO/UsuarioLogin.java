package com.gestion.tiempo.usuario.DTO;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class UsuarioLogin {

    private String usuario;
    private String contrasena;

}
