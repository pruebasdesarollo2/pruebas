package com.gestion.tiempo.autenticacion.servicio;

import com.gestion.tiempo.usuario.DTO.UsuarioDTO;
import com.gestion.tiempo.usuario.DTO.UsuarioLogin;
import com.gestion.tiempo.usuario.DTO.UsuarioRegistro;
import com.gestion.tiempo.usuario.entidad.Usuario;
import com.gestion.tiempo.usuario.servicio.UsuarioServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AutenticacionServicio {

    @Autowired
    private UsuarioServicio usuarioServicio;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public UsuarioDTO registroUsuario(UsuarioRegistro usuarioRegistro) {
        return usuarioServicio.crearUsuarioRegistro(usuarioRegistro);
    }

    public UsuarioDTO loginUsuario(UsuarioLogin usuarioLogin) {
        Usuario usuario = usuarioServicio.buscarUsuarioPorNombreLogin(usuarioLogin.getUsuario());

        UsuarioDTO usuarioDTO = new UsuarioDTO();

        if (usuario != null) {
            if (passwordEncoder.matches(usuarioLogin.getContrasena(), usuario.getContrasena())) {
                usuarioDTO = usuarioServicio.casteoUsuario(usuario);
            }
        }

        return usuarioDTO;
    }
}
