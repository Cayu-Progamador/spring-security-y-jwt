package practica.practica.dto;

import java.util.Date;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VentaDto {
    private Long idVenta;
    private Date fecha;
    private List<DetalleVentaDto> detalles;//incluye los detalles
}
