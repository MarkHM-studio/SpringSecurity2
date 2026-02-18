package com.idat.security2.dto;

import lombok.Data;

import java.util.Set;

@Data
public class UsuarioRegistroRequest {

    private String nombre;
    private String apellido;
    private String usuario;
    private String password;
    private String email;

    private Set<Long> rolesIds;
}
