package vallegrande.edu.pe.WebFlux.repository;

import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import vallegrande.edu.pe.WebFlux.model.Product;

public interface ProductRepository extends ReactiveMongoRepository<Product, String> {
}
