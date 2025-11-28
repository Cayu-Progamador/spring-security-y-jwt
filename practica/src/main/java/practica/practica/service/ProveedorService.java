package practica.practica.service;

import java.util.List;

import practica.practica.dto.ProveedorDto;

public interface ProveedorService {
    List<ProveedorDto> listarProveedores();
    
    //anadir proveedor 
    public ProveedorDto addProveedor (ProveedorDto dto);
}
