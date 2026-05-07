package cl.duoc.api_productos.Service;

import cl.duoc.api_productos.Model.productoModel;
import cl.duoc.api_productos.Repository.productoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class productoService {
    @Autowired
    private final productoRepository repository;

    public productoService(productoRepository repository){
        this.repository = repository;
    }
    // regla de negocio: listar todos los productos
    public List<productoModel> listarCliente(){
        return repository.findAll();
    }
    // regla de negocio: agregar un nuevo producto
    public void agregarProducto(productoModel producto){
        repository.save(producto);
    }
    // regla de negocio: eliminar unidad por nombre del libro
    public void eliminarProducto(String nombreLibro){
        repository.deleteByNombreLibro(nombreLibro);

    }

}
