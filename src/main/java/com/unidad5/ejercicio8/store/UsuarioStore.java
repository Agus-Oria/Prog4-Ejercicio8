package com.unidad5.ejercicio8.store;


import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.unidad5.ejercicio8.model.Usuario;

import java.util.ArrayList;
import java.util.List;

@Component
public class UsuarioStore {
    // Lista en memoria que actúa como "base de datos"
    // Se inicializa con un usuario ADMIN de ejemplo
    private List<Usuario> usuarios = new ArrayList<>();
    
    // Contador para simular el auto-incremento de IDs
    private long contadorId = 1;

    // El PasswordEncoder se inyecta para inicializar los usuarios de prueba
    public UsuarioStore(PasswordEncoder encoder) {
        // Usuario ADMIN de prueba (password: "admin123")
        List<String> rolesAdmin = new ArrayList<>(); 
        rolesAdmin.add("ROLE_ADMIN");
        usuarios.add(new Usuario(contadorId++, "admin", encoder.encode("admin123"), "admin@gmail.com", rolesAdmin));
        
        // Usuario BIBLIOTECARIO de prueba (password: "bibliotecario123")
        List<String> rolesBiblio = new ArrayList<>(); 
        rolesBiblio.add("ROLE_BIBLIOTECARIO");
        usuarios.add(new Usuario(contadorId++, "biblio", encoder.encode("bibliotecario123"), "biblio@gmail.com", rolesBiblio));
    }
    
     // Guardar un nuevo usuario en la lista
    public void guardar(Usuario usuario) { 
        usuario.setId(contadorId++); 
        usuarios.add(usuario); 
    }

    // Buscar un usuario por su username
    // Retorna null si no lo encuentra
    public Usuario buscarPorUsername(String username) {
        for (Usuario u : usuarios) 
            if (u.getUsername().equals(username)) 
                return u;
        return null;
    }
    
    // Verificar si ya existe un usuario con ese username
    public boolean existeUsername(String username) {
        for (Usuario u : usuarios) 
            if (u.getUsername().equals(username)) 
                return true;
        return false;
    }
    

    // Verificar si ya existe un usuario con ese email
    public boolean existeEmail(String email) {
        for (Usuario u : usuarios) 
            if (u.getEmail().equals(email)) 
                return true;
        return false;
    }

    // Retornar todos los usuarios (útil para debugging)
    public List<Usuario> obtenerTodos() { 
        return usuarios; 
    }
}