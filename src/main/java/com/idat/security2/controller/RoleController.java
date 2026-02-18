package com.idat.security2.controller;

import com.idat.security2.entity.Role;
import com.idat.security2.service.RoleService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/roles")
@RequiredArgsConstructor
public class RoleController {

    private final RoleService roleService;

    @PostMapping
    public ResponseEntity<Role> crear(@RequestBody Role role){
        Role nuevoRole = roleService.guardar(role);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoRole);
    }
}
