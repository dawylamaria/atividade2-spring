package br.edu.catolica.ppi.mapper;

import br.edu.catolica.ppi.domain.Product;
import br.edu.catolica.ppi.dto.ProductDTO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    Product dtoToEntity(ProductDTO dto);

    ProductDTO entityToDTO(Product entity);
}
