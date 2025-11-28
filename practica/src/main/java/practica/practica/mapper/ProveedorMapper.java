package practica.practica.mapper;

import java.util.ArrayList;
import java.util.stream.Collectors;

import practica.practica.dto.ProveedorDto;
import practica.practica.entity.Proveedor;

public class ProveedorMapper {

    // entidad a dto
    public static ProveedorDto tDto(Proveedor proveedor){
        if(proveedor == null){
            throw new RuntimeException("El proveedor no puede ser null");
        }
        return ProveedorDto.builder()
                .idProveedor(proveedor.getIdProveedor())
                .nombre(proveedor.getNombre())
                .apellido(proveedor.getApellido())
                //convertimos la lista de producto a solo id 
                .productosId(
                    proveedor.getProductos() != null ? 
                    proveedor.getProductos()
                            .stream()
                            .map(producto -> producto.getIdProducto())
                            .collect(Collectors.toList())
                            : new ArrayList<>()
                        )
                        .build();
    }

    //fto a entidad
    public static Proveedor toentity(ProveedorDto dto){
        if(dto == null) {
            throw new RuntimeException("El dto no puede ser null");
        }
        Proveedor proveedor = new Proveedor();
        proveedor.setIdProveedor(dto.getIdProveedor());
        proveedor.setNombre(dto.getNombre());
        proveedor.setApellido(dto.getApellido());
        return proveedor;
    }

}
