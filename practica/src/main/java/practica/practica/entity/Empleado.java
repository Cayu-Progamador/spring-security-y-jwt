package practica.practica.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor

@Table(name = "empleado")
public class Empleado {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;
    private String apellido;
    private Boolean activo = true;
    private String email;

    @OneToOne(mappedBy = "empleado", cascade = CascadeType.ALL)
    @JsonIgnore // <-- Ignora el campo completamente al serializar Empleado // <-- Lado "hijo" o de retroceso, se serializará como null
    private Usuario usuario;
}
