package com.gestion.tiempo.usuario.servicio;

import com.gestion.tiempo.usuario.DTO.UsuarioDTO;
import com.gestion.tiempo.usuario.DTO.UsuarioRegistro;
import com.gestion.tiempo.usuario.entidad.Usuario;
import com.gestion.tiempo.usuario.repositorio.UsuarioRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.Period;
import java.util.Date;

@Service
public class UsuarioServicio {
    @Autowired
    private UsuarioRepositorio usuarioRepositorio;
    @Autowired
    private PasswordEncoder passwordEncoder;

    public Usuario buscarUsuarioPorNombreLogin(String nombre) {
        return usuarioRepositorio.findByNombreUsuario(nombre);
    }

    public UsuarioDTO crearUsuarioRegistro(UsuarioRegistro usuarioRegistro) {
        UsuarioDTO usuarioDTO = new UsuarioDTO();
        if (usuarioRegistro != null) {
            Usuario usuario = casteoUsuarioRegistro(usuarioRegistro);
            usuarioDTO = casteoUsuario(usuarioRepositorio.save(usuario));

        }
        return usuarioDTO;
    }

    public UsuarioDTO editarUsuario(UsuarioDTO usuarioDTO) {
        if (usuarioDTO != null) {
            Usuario usuario = usuarioRepositorio.findById(usuarioDTO.getId()).orElse(null);


        }
        return usuarioDTO;
    }



    public UsuarioDTO casteoUsuario(Usuario usuario) {
        UsuarioDTO usuarioDTO = new UsuarioDTO();
        if (usuario != null) {
            usuarioDTO.setNombreUsuario(usuario.getNombreUsuario());
            usuarioDTO.setUsuarioActivo(usuario.isUsuarioActivo());
            usuarioDTO.setId(usuario.getId());
            usuarioDTO.setNombre(usuario.getNombre());
            usuarioDTO.setNumeroCelular(usuario.getNumeroCelular());
            usuarioDTO.setCorreoElectronico(usuario.getCorreoElectronico());
        }
        return usuarioDTO;
    }

    private Usuario casteoUsuarioRegistro(UsuarioRegistro usuarioRegistro) {
        Usuario usuario = new Usuario();
        if (usuarioRegistro != null) {
            usuario.setNombre(usuarioRegistro.getNombre());
            usuario.setNumeroCelular(usuarioRegistro.getNumeroCelular());
            usuario.setCorreoElectronico(usuarioRegistro.getCorreoElectronico());
            usuario.setFechaCumpleanos(usuarioRegistro.getFechaCumpleanos());
            usuario.setEdad(Period.between(usuarioRegistro.getFechaCumpleanos(),LocalDate.now()).getYears());
            usuario.setFechaInicioApp(LocalDate.now());
            usuario.setUsuarioActivo(true);
            usuario.setNombreUsuario(usuarioRegistro.getNombreUsuario());
            usuario.setContrasena(passwordEncoder.encode(usuarioRegistro.getContrasena()));
        }
        return usuario;
    }


}
