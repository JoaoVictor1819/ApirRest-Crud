package joao.Podutos.ApiProduct.repositori;

import joao.Podutos.ApiProduct.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepostory extends JpaRepository<Product, Long> {
}
