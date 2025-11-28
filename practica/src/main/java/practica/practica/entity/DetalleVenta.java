package practica.practica.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "DetalleVenta")
public class DetalleVenta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idDetalle")
    private Long idDetalle;

    private Integer cantidad;
    
    @Column(name = "precio_venta")
    private Double precioVenta;

    private Double subtotal;
    //N:1 venta
    @ManyToOne
    @JoinColumn(name =  "idVenta")
    private Venta venta;

    //N:1 producto
    @ManyToOne
    @JoinColumn(name = "idProducto")
    private Producto producto;
}

