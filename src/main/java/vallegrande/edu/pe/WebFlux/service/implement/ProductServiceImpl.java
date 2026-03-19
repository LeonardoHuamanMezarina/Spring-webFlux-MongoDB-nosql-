package vallegrande.edu.pe.WebFlux.service.implement;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import vallegrande.edu.pe.WebFlux.model.Product;
import vallegrande.edu.pe.WebFlux.repository.ProductRepository;
import vallegrande.edu.pe.WebFlux.service.ProductService;

import java.util.Optional;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    public ProductServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public Flux<Product> findAll() {
        return productRepository.findAll();
    }

    @Override
    public Mono<Product> findById(String id) {
        return productRepository.findById(id)
                .switchIfEmpty(Mono.error(new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found")));
    }

    @Override
    public Mono<Product> create(Product product) {
        product.setId(null);
        return productRepository.save(product);
    }

    @Override
    public Mono<Product> update(String id, Product product) {
        return findById(id)
                .map(existing -> mapForUpdate(existing, product))
                .flatMap(productRepository::save);
    }

    @Override
    public Mono<Void> delete(String id) {
        return findById(id)
                .flatMap(existing -> productRepository.deleteById(existing.getId()));
    }

    private Product mapForUpdate(Product existing, Product incoming) {
        existing.setName(Optional.ofNullable(incoming.getName()).orElse(existing.getName()));
        existing.setDescription(Optional.ofNullable(incoming.getDescription()).orElse(existing.getDescription()));
        existing.setPrice(Optional.ofNullable(incoming.getPrice()).orElse(existing.getPrice()));
        existing.setStock(Optional.ofNullable(incoming.getStock()).orElse(existing.getStock()));
        existing.setCategory(Optional.ofNullable(incoming.getCategory()).orElse(existing.getCategory()));
        existing.setAvailable(Optional.ofNullable(incoming.getAvailable()).orElse(existing.getAvailable()));
        existing.setCreatedAt(Optional.ofNullable(incoming.getCreatedAt()).orElse(existing.getCreatedAt()));
        return existing;
    }
}
