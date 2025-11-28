package practica.practica.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import practica.practica.entity.Proveedor;

@Repository
public interface ProveedorRepository extends JpaRepository<Proveedor,Long>{

    boolean existsByNombreAndApellido(String nombre, String apellido);
}
