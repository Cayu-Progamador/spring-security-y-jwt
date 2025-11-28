package practica.practica.mapper;

import practica.practica.dto.ProductoDto;
import practica.practica.entity.Producto;
import practica.practica.entity.Proveedor;

public class ProductoMapper {
    //dto a entidad
    public static Producto toEntity(ProductoDto dto, Proveedor proveedor){
        Producto producto = new Producto();
        producto.setIdProducto(dto.getIdProducto());
        producto.setNombre(dto.getNombre());
        producto.setPrecio(dto.getPrecio());
        producto.setProveedor(proveedor);
        return producto;
    }

    //entidad a dto
    public static ProductoDto toDto(Producto producto){
        ProductoDto dto = new ProductoDto();
        dto.setIdProducto(producto.getIdProducto());
        dto.setNombre(producto.getNombre());
        dto.setPrecio(producto.getPrecio());
        dto.setProveedorId(
            producto.getProveedor() != null 
            ? producto.getProveedor().getIdProveedor() 
            :null
        );
        return dto;
    }
}
