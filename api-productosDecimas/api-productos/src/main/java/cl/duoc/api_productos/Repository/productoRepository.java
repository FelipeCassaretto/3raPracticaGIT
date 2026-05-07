package cl.duoc.api_productos.Repository;

import cl.duoc.api_productos.Model.productoModel;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface productoRepository extends JpaRepository<productoModel, Long> {

    @Transactional
    void deleteByNombreLibro(String nombre);

}
