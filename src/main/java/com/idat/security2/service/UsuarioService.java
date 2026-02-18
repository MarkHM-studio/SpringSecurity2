package com.idat.security2.service;

import com.idat.security2.dto.UsuarioRegistroRequest;
import com.idat.security2.entity.Role;
import com.idat.security2.entity.Usuario;
import com.idat.security2.repository.RoleRepository;
import com.idat.security2.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public Usuario registrar(UsuarioRegistroRequest request) {

        Usuario usuario = new Usuario();
        usuario.setNombre(request.getNombre());
        usuario.setApellido(request.getApellido());
        usuario.setUsuario(request.getUsuario());
        usuario.setEmail(request.getEmail());
        usuario.setPassword(passwordEncoder.encode(request.getPassword()));

        Set<Role> roles = new HashSet<>(
                roleRepository.findAllById(request.getRolesIds())
        );

        usuario.setRoles(roles);

        return usuarioRepository.save(usuario);
    }
}

