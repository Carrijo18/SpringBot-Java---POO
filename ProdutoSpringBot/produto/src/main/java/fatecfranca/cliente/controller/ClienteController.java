package fatecfranca.cliente.controller;

import fatecfranca.cliente.model.Cliente;
import fatecfranca.cliente.service.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    @Autowired // injeção de dependência

    private ClienteService service;

    @GetMapping // GET
    public ResponseEntity<List<Cliente>> listar(){
        // mostra sucesso se ok
        return ResponseEntity.ok(service.listar());
    }





    @PostMapping
    public ResponseEntity<Cliente> criar(@RequestBody Cliente c){
        Cliente criado = service.criar(c);
        URI uri = URI.create("/clientesc/" + criado.getId());
        // return status sucesso 201
        return ResponseEntity.created(uri).body(criado);
    }




    @DeleteMapping ("/{id}")
    public ResponseEntity<Void> remover(@PathVariable long id) {
        return service.remover(id) ?
                ResponseEntity.noContent().build():
                ResponseEntity.notFound().build();
    }




    @PatchMapping ("/{id}")
    public ResponseEntity<Cliente> atualizar(
            @PathVariable Long id,
            @RequestBody Cliente produto
            ){
            Cliente ret = service.atualizar(id, produto);
            if (ret == null){
                // não achou
                return ResponseEntity.notFound().build();
            }
            else {
                return ResponseEntity.ok(ret);
        }
    }
}
