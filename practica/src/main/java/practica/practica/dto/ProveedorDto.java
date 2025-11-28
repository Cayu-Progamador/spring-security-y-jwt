package practica.practica.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProveedorDto {
    private Long idProveedor;
    private String nombre;
    private String apellido;

    //lista los productos que dio el proveedor
    private List<Long> productosId;
}
