package practica.practica.dto;

import java.util.Date;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PedidoDto {
    private Long idPedido;
    private Date fecha;
    private Long proveedorId;
    private List<DetallePedidoDto>detalles;
}
