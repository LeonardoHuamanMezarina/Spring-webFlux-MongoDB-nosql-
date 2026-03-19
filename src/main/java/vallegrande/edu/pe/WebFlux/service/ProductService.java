package vallegrande.edu.pe.WebFlux.service;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import vallegrande.edu.pe.WebFlux.model.Product;

public interface ProductService {

    Flux<Product> findAll();

    Mono<Product> findById(String id);

    Mono<Product> create(Product product);

    Mono<Product> update(String id, Product product);

    Mono<Void> delete(String id);
}
