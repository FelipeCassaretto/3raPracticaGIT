package cl.duoc.api_productos.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
@Entity
public class productoModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long ID;

    @Column
    @NotBlank
    private String nombreLibro;

    @Column
    private Double precio;

    @Column
    @NotBlank
    private String categoria;
}
