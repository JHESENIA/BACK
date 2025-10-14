package com.empresa.service;

import com.empresa.entity.Empleado;
import com.empresa.repository.EmpleadoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private EmpleadoRepository empleadoRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Empleado empleado = empleadoRepository.findByCorreo(username)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado: " + username));



        // Validar que el empleado tenga rol asignado
        if (empleado.getRol() == null) {
            throw new UsernameNotFoundException("El usuario no tiene rol asignado: " + username);
        }

        // Crear el usuario con rol
        return new User(
                empleado.getCorreo(),
                empleado.getPassword(),
                Collections.singletonList(new SimpleGrantedAuthority("ROLE_" + empleado.getRol().getNombre().toUpperCase()))
        );


    }
}
