package com.idat.security2.service;

import com.idat.security2.dto.LoginRequest;
import com.idat.security2.dto.LoginResponse;
import com.idat.security2.entity.Usuario;
import com.idat.security2.repository.UsuarioRepository;
import com.idat.security2.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;
    private final UsuarioRepository usuarioRepository;

    public LoginResponse login(LoginRequest loginRequest) {
        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            loginRequest.getUsuario(),
                            loginRequest.getPassword()
                    )
            );

            UserDetails userDetails = (UserDetails) authentication.getPrincipal();

            String token = jwtUtil.generateToken(userDetails);

            Usuario usuario = usuarioRepository.findByUsuario(
                    loginRequest.getUsuario()
            ).orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

            List<String> roles = usuario.getRoles().stream()
                            .map(role -> role.getNombre())
                                    .collect(Collectors.toList());

            long expireAt = System.currentTimeMillis() + jwtUtil.getExpirationTime();

            return LoginResponse.builder()
                            .token(token)
                                    .usuario(usuario.getUsuario())
                                            .nombre(usuario.getNombre() + " " + usuario.getApellido())
                                                    .roles(roles)
                                                            .expiresAt(expireAt)
                                                                    .build();

        } catch (Exception e) {
            e.printStackTrace(); // 🔥 para ver el error real
            throw new RuntimeException("Credenciales Inválidas");
        }
    }
}
