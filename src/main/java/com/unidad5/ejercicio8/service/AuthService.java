package com.unidad5.ejercicio8.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.unidad5.ejercicio8.dto.RegisterRequestDTO;
import com.unidad5.ejercicio8.model.Usuario;
import com.unidad5.ejercicio8.store.UsuarioStore;

import java.util.ArrayList;
import java.util.List;

@Service
public class AuthService {
    
    @Autowired private UsuarioStore usuarioStore;
    
    @Autowired private PasswordEncoder passwordEncoder;
    
    public void registrar(RegisterRequestDTO dto) {
    
        // Crear el nuevo usuario como un POJO simple
        Usuario usuario = new Usuario();
        usuario.setUsername(dto.getUsername());
        usuario.setEmail(dto.getEmail());
        
        // Hashear la contraseña ANTES de guardarla (nunca en texto plano)
        usuario.setPassword(passwordEncoder.encode(dto.getPassword()));
        
        List<String> roles = new ArrayList<>();
        
         // Asignar ROLE_LECTOR por defecto
        roles.add("ROLE_LECTOR");
        
        usuario.setRoles(roles);
        
        // Guardar en la lista en memoria
        usuarioStore.guardar(usuario);
    }
}
