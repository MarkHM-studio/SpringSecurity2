package com.idat.security2.controller;

import com.idat.security2.dto.UsuarioRegistroRequest;
import com.idat.security2.entity.Usuario;
import com.idat.security2.service.UsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/usuarios")
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioService usuarioService;

    @PostMapping
    public ResponseEntity<Usuario> registrar(@RequestBody UsuarioRegistroRequest request) {
        return ResponseEntity.ok(usuarioService.registrar(request));
    }
}

