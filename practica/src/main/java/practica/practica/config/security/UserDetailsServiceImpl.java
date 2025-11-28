package practica.practica.config.security;

import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import practica.practica.entity.Usuario;
import practica.practica.repository.UsuarioRepository;

@Service
public class UserDetailsServiceImpl implements UserDetailsService  {

     @Autowired
    private UsuarioRepository usuarioRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Usuario usuario = usuarioRepository.findByUsername(username)
            .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado"));

        return new org.springframework.security.core.userdetails.User(
            usuario.getUsername(),
            usuario.getPassword(), // contraseña encriptada
            usuario.getRoles().stream()
                   .map(rol -> new SimpleGrantedAuthority("ROLE_" + rol.getNombre()))
                   .collect(Collectors.toList())
        );
    }
}
