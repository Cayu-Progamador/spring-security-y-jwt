package practica.practica.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DetallePedidoDto {
    private Long idDetalle;
    private Long pedidoId;
    private Long productoId;
    private Integer cantidad;
}
