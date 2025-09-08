package br.edu.catolica.ppi.service;

import br.edu.catolica.ppi.domain.Product;
import br.edu.catolica.ppi.dto.ProductDTO;
import br.edu.catolica.ppi.exception.ProductAlreadyExistsException;
import br.edu.catolica.ppi.mapper.ProductMapper;
import br.edu.catolica.ppi.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import static br.edu.catolica.ppi.constants.ProductConstants.PRODUCT_ALREADY_EXISTS;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository repository;
    private final ProductMapper mapper;

    public void save(ProductDTO dto) {
        repository.findByDescriptionAndMakerAndIsActiveTrue(dto.getDescription(), dto.getMaker())
                .ifPresent(p -> { throw new ProductAlreadyExistsException(PRODUCT_ALREADY_EXISTS); });

        repository.save(mapper.dtoToEntity(dto));
    }

    public Page<ProductDTO> findAll(Pageable pageable) {
        return repository.findAll(pageable).map(mapper::entityToDTO);
    }

    public void update(Long id, ProductDTO dto) {
        var product = repository.findById(id).orElseThrow();
        product.setDescription(dto.getDescription());
        product.setPrice(dto.getPrice());
        product.setMaker(dto.getMaker());
        repository.save(product);
    }

    public void delete(Long id) {
        var product = repository.findById(id).orElseThrow();
        product.setIsActive(false);
        repository.save(product);
    }
}
