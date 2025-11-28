package practica.practica.entity;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "Producto")  
public class Producto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idProducto")
    private Long idProducto;

    private String nombre;

    private Double precio;

    //N:1 proveedor
    @ManyToOne
    @JoinColumn(name = "idProveedor")
    private Proveedor proveedor;

    //1:N detalle pedidos 
    @OneToMany(mappedBy = "producto")
    private List<DetallePedido> detallePedidos;
    //1:N detalleVentaa
    @OneToMany(mappedBy = "producto")
    private List<DetalleVenta> detalleVentas;


}
