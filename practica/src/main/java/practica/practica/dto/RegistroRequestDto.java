package practica.practica.dto;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class RegistroRequestDto {
    // Credenciales de acceso
    private String username;
    private String password;
    
    // Relación con el empleado
    // Solo necesitamos el ID del empleado, NO el objeto Empleado completo.
    private Long empleadoId; 
    
    // Roles deseados (lo que el cliente especifica: ["ROLE_ADMIN"])
    private List<String> roles;
}
