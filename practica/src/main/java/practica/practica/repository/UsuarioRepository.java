package practica.practica.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import practica.practica.entity.Usuario;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    Optional<Usuario> findByUsername(String username);

    // NUEVO MÉTODO REQUERIDO: Busca un usuario por el ID del Empleado asociado
    Optional<Usuario> findByEmpleadoId(Long empleadoId);



}
