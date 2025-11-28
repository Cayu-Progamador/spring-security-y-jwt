package practica.practica.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DetalleVentaDto {
    private Long idDetalle;
    private Long ventaId;
    private Long productoId;
    private Double subtotal;
    private Integer cantidad;
    private Double precioVenta;
}
