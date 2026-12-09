package com.gestion.tiempo.autenticacion.controlador;

import com.gestion.tiempo.autenticacion.servicio.AutenticacionServicio;
import com.gestion.tiempo.usuario.DTO.UsuarioDTO;
import com.gestion.tiempo.usuario.DTO.UsuarioLogin;
import com.gestion.tiempo.usuario.DTO.UsuarioRegistro;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/autenticacion")
public class AutenticacionControlador {
    @Autowired
    private AutenticacionServicio autenticacionServicio;

    @PostMapping("/registro/usuario")
    public UsuarioDTO registroUsuario(@RequestBody UsuarioRegistro usuarioRegistro){
        return autenticacionServicio.registroUsuario(usuarioRegistro);
    }

    @GetMapping("/login/usuario")
    public UsuarioDTO loginUsuario(@RequestBody UsuarioLogin usuarioLogin){
        return autenticacionServicio.loginUsuario(usuarioLogin);
    }
}
