package com.example.Prova.controllers;


import com.example.Prova.services.ProdutoService;
import com.example.Prova.models.ProdutoEntity;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/produtos")
public class ProdutoController {

    private final ProdutoService produtoService;

    public ProdutoController(ProdutoService produtoService) {
        this.produtoService = produtoService;
    }

    @PostMapping
    ResponseEntity<ProdutoEntity> criarProduto(@RequestBody ProdutoEntity produto) {
        ProdutoEntity produtoEntity = produtoService.createProduct(produto);

        return ResponseEntity.status(HttpStatus.CREATED).body(produto);
    }

    @GetMapping
    ResponseEntity<List<ProdutoEntity>> listarProduto() {
        return ResponseEntity.ok(produtoService.listProducts());
    }

    @GetMapping("/{id}")
    ResponseEntity<ProdutoEntity> buscarPorId(@PathVariable Long id) {
        return produtoService.findProductById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    ResponseEntity<ProdutoEntity> atualizarProduto(@PathVariable Long id, @RequestBody ProdutoEntity product) {
        ProdutoEntity updatedProduct = produtoService.updateProduct(id, product);

        if (updatedProduct == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(updatedProduct);
    }

    @DeleteMapping("/{id}")
    ResponseEntity<ProdutoEntity> deletarProduto(@PathVariable Long id) {
        if (produtoService.findProductById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        produtoService.deleteProduct(id);

        return ResponseEntity.noContent().build();
    }
}
