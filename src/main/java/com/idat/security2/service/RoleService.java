package com.idat.security2.service;

import com.idat.security2.entity.Role;
import com.idat.security2.repository.RoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RoleService {

    private final RoleRepository roleRepository;

    public Role guardar(Role role){
        return roleRepository.save(role);
    }
}
