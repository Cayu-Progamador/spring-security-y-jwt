package practica.practica.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import practica.practica.dto.ProveedorDto;
import practica.practica.service.ProveedorService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/api/proveedor")
public class ProveedorController {
    @Autowired
    private ProveedorService proveedorService;

    @GetMapping()
    public ResponseEntity<List<ProveedorDto>> getdataPeveedor() {
        var datos = proveedorService.listarProveedores();
        return ResponseEntity.ok(datos);
    }


    @PostMapping()
    public ResponseEntity<ProveedorDto> creearProveedor(@RequestBody ProveedorDto dto ){
        ProveedorDto guardarDatos = proveedorService.addProveedor(dto);
        return ResponseEntity.ok().body(guardarDatos);
    }
    
}
