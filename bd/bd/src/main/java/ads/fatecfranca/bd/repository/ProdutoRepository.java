package ads.fatecfranca.bd.repository;

import ads.fatecfranca.bd.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends
        JpaRepository<Produto, Long>{
    //findAll(), findById(id), save(entity), delete(entity)
}

