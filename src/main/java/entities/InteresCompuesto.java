package entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name="interescompuesto")
@Getter @Setter
public class InteresCompuesto {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private int id;
    @Column(name = "capital", nullable=false)
    private float Capital;
    @Column(name = "tasa", nullable=false)
    private float Tasa;
    @Column(name = "tiempo", nullable=false)
    private float Tiempo;
    @Column(name = "interes", nullable=false)
    private float Interes;
    @Column(name = "monto", nullable=false)
    private float Monto;
    @Column(name = "tipo", nullable=false)
    private String Tipo;
}
