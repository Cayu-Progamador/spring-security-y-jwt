package practica.practica.mapper;

import java.util.stream.Collectors;

import practica.practica.dto.DetalleVentaDto;
import practica.practica.dto.VentaDto;
import practica.practica.entity.Venta;

public class VentaMapper {
    /// dto a entidad
    public static VentaDto toDto(Venta venta) {
        return VentaDto.builder()
                .idVenta(venta.getIdVenta())
                .fecha(venta.getFecha())
                .detalles(
                        venta.getDetalles() != null ? venta.getDetalles()
                                .stream()
                                .map(d -> DetalleVentaDto.builder()
                                        .idDetalle(d.getIdDetalle())
                                        .ventaId(venta.getIdVenta())
                                        .productoId(d.getProducto() != null ? d.getProducto().getIdProducto() : null)
                                        .cantidad(d.getCantidad())
                                        .precioVenta(d.getPrecioVenta())
                                        .subtotal(d.getSubtotal())
                                        .build())
                                .collect(Collectors.toList())
                                : null)
                .build();

    }

}
