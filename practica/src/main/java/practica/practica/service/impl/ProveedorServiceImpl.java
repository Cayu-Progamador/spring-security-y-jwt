package practica.practica.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import practica.practica.dto.ProveedorDto;
import practica.practica.entity.Proveedor;
import practica.practica.mapper.ProveedorMapper;
import practica.practica.repository.ProveedorRepository;
import practica.practica.service.ProveedorService;

@Service
public class ProveedorServiceImpl implements ProveedorService{
    
    @Autowired
    private ProveedorRepository prodResi; 
    

    //lista de todos los proveedores con dto
    @Override
    public List<ProveedorDto> listarProveedores() {
        List<Proveedor> provedores = prodResi.findAll();

        return provedores.stream()
                .map(ProveedorMapper::tDto)
                .collect(Collectors.toList());
    }


    @Override
    public ProveedorDto addProveedor(ProveedorDto dto) {
       if(prodResi.existsByNombreAndApellido(dto.getNombre(),dto.getApellido())){
           throw new RuntimeException("El proveedor ya existe");
        }

        Proveedor proveedor = ProveedorMapper.toentity(dto);

        Proveedor guardado = prodResi.save(proveedor);
        
        return ProveedorMapper.tDto(guardado);
    }

    

}
