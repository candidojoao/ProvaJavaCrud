package com.example.Prova.services;

import com.example.Prova.models.ProdutoEntity;
import com.example.Prova.repository.ProdutoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProdutoService {
    private final ProdutoRepository produtoRepository;

    public ProdutoService(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    public ProdutoEntity createProduct(ProdutoEntity productEntity) {
        return produtoRepository.save(productEntity);
    }

    public List<ProdutoEntity> listProducts() {
        return produtoRepository.findAll();
    }

    public Optional<ProdutoEntity> findProductById(Long id) {
        return produtoRepository.findById(id);
    }

    public ProdutoEntity updateProduct(Long id, ProdutoEntity updatedProduct){
        Optional<ProdutoEntity> existentProduct = produtoRepository.findById(id);

        if (existentProduct.isPresent()){
            ProdutoEntity product = existentProduct.get();

            product.setStatus(updatedProduct.getStatus());
            product.setDescricao(updatedProduct.getDescricao());
            product.setPreco(updatedProduct.getPreco());
            product.setNome(updatedProduct.getNome());


            return produtoRepository.save(product);
        }
        return null;
    }

    public void deleteProduct(Long id){
        produtoRepository.deleteById(id);
    }
}
