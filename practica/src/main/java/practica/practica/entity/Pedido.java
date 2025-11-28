package practica.practica.entity;

import java.util.Date;
import java.util.List;

import jakarta.persistence.CascadeType;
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
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "Pedido")
public class Pedido {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idPedido;

    private Date fecha;

    //N:1 proveedor 
    @ManyToOne
    @JoinColumn(name = "idProveedor")
    private  Proveedor proveedor;

    //1:N detalle pedidos
    @OneToMany(mappedBy = "pedido" , cascade = CascadeType.ALL)
    private List<DetallePedido> detalles;
}
