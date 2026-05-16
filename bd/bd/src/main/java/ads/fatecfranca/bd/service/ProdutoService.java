package ads.fatecfranca.bd.service;

import ads.fatecfranca.bd.model.Produto;
import ads.fatecfranca.bd.repository.ProdutoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdutoService {
    private ProdutoRepository repo;
    //injeção de dependencia será pelo construtor de classe
    public ProdutoService(ProdutoRepository repo){
        this.repo = repo;
    }
    public List<Produto> listar(){
        return repo.findAll();
    }
    public Produto buscar(Long id){
        return repo.findById(id).orElseThrow( () -> new RuntimeException("Não Encontrado"));
    }
}
