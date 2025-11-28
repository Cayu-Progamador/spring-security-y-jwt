package practica.practica.service;

import java.util.List;

import practica.practica.dto.ProductoDto;

public interface ProductoService {

    public ProductoDto addProducto(ProductoDto dto);
    
    public List<ProductoDto> listar();

}
