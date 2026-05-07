package cl.duoc.api_productos.Controller;

import cl.duoc.api_productos.Model.productoModel;
import cl.duoc.api_productos.Service.productoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/productos")
public class productoController {

    private final productoService service;

    public productoController(productoService service){
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<productoModel>> listarHTTP(){
        return ResponseEntity.ok(service.listarCliente());
    }

    @DeleteMapping("/{nombreProducto}")
    public ResponseEntity<String> eliminarHTTP(@PathVariable String nombreProducto){
        try{
            service.eliminarProducto(nombreProducto);
            return ResponseEntity.status(HttpStatus.ACCEPTED).build();
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    @PostMapping
    public ResponseEntity<productoModel> agregarLibroHTTP(@Valid @RequestBody productoModel x){
        service.agregarProducto(x);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

}
