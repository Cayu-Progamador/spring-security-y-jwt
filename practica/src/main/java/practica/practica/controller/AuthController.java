package practica.practica.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import practica.practica.config.security.AuthService;
import practica.practica.dto.LoginRequestDto;
import practica.practica.dto.RegistroRequestDto;
import practica.practica.entity.Usuario;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    
    
    @PostMapping("/register")
    // 💡 CAMBIO CLAVE: Recibe el DTO y pasa el DTO al servicio
    public ResponseEntity<Usuario> register(@RequestBody RegistroRequestDto request) {

        // El servicio recibe el DTO, hace las validaciones,
        // crea el objeto Usuario y lo guarda en la BD.
        Usuario newUser = authService.registrarUsuario(request);

        return ResponseEntity.ok(newUser);
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginRequestDto request) {
        try {
            String token = authService.login(request.getUsername(), request.getPassword());
            return ResponseEntity.ok(token);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

   

}
