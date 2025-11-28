package practica.practica.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import practica.practica.dto.ProductoDto;
import practica.practica.entity.Producto;
import practica.practica.entity.Proveedor;
import practica.practica.mapper.ProductoMapper;
import practica.practica.repository.ProductoRepository;
import practica.practica.repository.ProveedorRepository;
import practica.practica.service.ProductoService;

@Service
public class ProductoServiceImpl implements ProductoService {
    @Autowired
    private ProveedorRepository proveedorRepository;
    @Autowired
    private ProductoRepository productoRepository;

    //añadir producto con proveedor que dio la venta
    @Override
    public ProductoDto addProducto(ProductoDto dto) {
        Proveedor proveedor = proveedorRepository.findById(dto.getProveedorId())
                .orElseThrow(()-> new RuntimeException("No existe proveedor con id " + dto.getProveedorId()));
        
        Producto producto = ProductoMapper.toEntity(dto, proveedor);
        
        Producto guardarproducto = productoRepository.save(producto);

        return ProductoMapper.toDto(guardarproducto);
    }

    public List<ProductoDto> listar() {
        return productoRepository.findAll()
                .stream()
                .map(ProductoMapper::toDto)
                .collect(Collectors.toList());
    }

}
