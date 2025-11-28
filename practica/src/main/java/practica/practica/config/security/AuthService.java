package practica.practica.config.security;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import practica.practica.config.exception.ResourceConflictException;
import practica.practica.config.exception.ResourceNotFoundException;
import practica.practica.config.jwt.JwtUtil;
import practica.practica.dto.RegistroRequestDto;
import practica.practica.entity.Empleado;
import practica.practica.entity.Rol;
import practica.practica.entity.Usuario;
import practica.practica.repository.EmpleadoRepository;
import practica.practica.repository.RolRepository;
import practica.practica.repository.UsuarioRepository;

@Service
public class AuthService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private RolRepository rolRepository;

    @Autowired
    private EmpleadoRepository empleadoRepository;

    @Autowired
    private JwtUtil jwtUtil;

    // Registrar usuario
    // Registrar usuario (Acepta el DTO y maneja la lógica de roles)
    public Usuario registrarUsuario(RegistroRequestDto request) { // <-- ¡La firma cambia!

        // 1. Validar unicidad de Username
        if (usuarioRepository.findByUsername(request.getUsername()).isPresent()) {
            throw new ResourceConflictException("El username ya está registrado");
        }

        // 2. Validar que el empleado no tenga ya un usuario asociado
        Long empleadoId = request.getEmpleadoId();
        if (usuarioRepository.findByEmpleadoId(empleadoId).isPresent()) {
            throw new ResourceConflictException("El empleado con ID " + empleadoId + " ya tiene un usuario asociado.");
        }

        // 3. Validar que el empleado exista
        Empleado empleado = empleadoRepository.findById(empleadoId)
                .orElseThrow(() -> new ResourceNotFoundException("Empleado no encontrado con ID: " + empleadoId));

        // 4. Crear y configurar la entidad Usuario
        Usuario usuario = new Usuario();
        usuario.setUsername(request.getUsername());
        usuario.setEmpleado(empleado);
        usuario.setActivo(true);

        // 5. Encriptar la contraseña
        usuario.setPassword(passwordEncoder.encode(request.getPassword()));

        // 6. ASIGNACIÓN DINÁMICA DE ROLES <-- Aquí está el cambio clave
        usuario.setRoles(asignarRolesDesdeRequest(request.getRoles()));

        // 7. Guardar en la base de datos
        return usuarioRepository.save(usuario);
    }

    // ... (método login)

    // Nuevo método para manejar la asignación de roles
    private List<Rol> asignarRolesDesdeRequest(List<String> roleNames) {
        // Si la lista de roles está vacía o es null, asignamos el rol por defecto.
        if (roleNames == null || roleNames.isEmpty()) {
            Rol defaultRole = rolRepository.findByNombre("ROLE_USER")
                    .orElseThrow(() -> new ResourceNotFoundException("Rol por defecto 'ROLE_USER' no encontrado."));
            return List.of(defaultRole);
        } else {
            // Buscamos y asignamos los roles especificados por el cliente
            return roleNames.stream()
                    .map(roleName -> rolRepository.findByNombre(roleName)
                            .orElseThrow(() -> new ResourceNotFoundException("Rol no encontrado: " + roleName)))
                    .toList();
        }
    }

    // Login
    public String login(String username, String password) throws Exception {
        Usuario usuario = usuarioRepository.findByUsername(username)
                .orElseThrow(() -> new Exception("Usuario no encontrado"));

        if (!passwordEncoder.matches(password, usuario.getPassword())) {
            throw new Exception("Contraseña incorrecta");
        }

        return jwtUtil.generateToken(usuario.getUsername());
    }
}
