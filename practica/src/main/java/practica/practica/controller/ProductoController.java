package practica.practica.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import practica.practica.dto.ProductoDto;
import practica.practica.service.ProductoService;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {
    
    @Autowired
    private  ProductoService productoService;

    @PostMapping
    public ResponseEntity<ProductoDto> crearProducto( @RequestBody ProductoDto dto) {
        return ResponseEntity.ok(productoService.addProducto(dto));
    } 

    @GetMapping
    public ResponseEntity<List<ProductoDto>> listarProductos() {
        return ResponseEntity.ok(productoService.listar());
    }
}
