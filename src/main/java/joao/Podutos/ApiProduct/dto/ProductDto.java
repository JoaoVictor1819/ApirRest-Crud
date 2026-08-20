package joao.Podutos.ApiProduct.dto;

import java.math.BigDecimal;

public record ProductDto(String name, BigDecimal price,String description,String category) {
}
