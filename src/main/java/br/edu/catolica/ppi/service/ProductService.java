package br.edu.catolica.ppi.service;

import br.edu.catolica.ppi.domain.Product;
import br.edu.catolica.ppi.dto.ProductDTO;
import br.edu.catolica.ppi.mapper.ProductMapper;
import br.edu.catolica.ppi.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    public void create(ProductDTO dto) {
        if(productRepository.existsByDescriptionAndMakerAndIsActiveTrue(dto.getDescription(), dto.getMaker())) {
            throw new RuntimeException("Produto já existe para este fabricante");
        }
        var product = productMapper.dtoToEntity(dto);
        product.setIsActive(Boolean.valueOf(true));
        productRepository.save(product);
    }

    public void update(Long id, ProductDTO dto) {
        var product = productRepository.findByIdAndIsActiveTrue(id)
                .orElseThrow(() -> new RuntimeException("Produto não encontrado"));

        if(productRepository.existsByDescriptionAndMakerAndIsActiveTrue(dto.getDescription(), dto.getMaker()) &&
                !(product.getDescription().equals(dto.getDescription()) && product.getMaker().equals(dto.getMaker()))) {
            throw new RuntimeException("Produto duplicado para este fabricante");
        }

        product.setDescription(dto.getDescription());
        product.setPrice(dto.getPrice());
        product.setMaker(dto.getMaker());
        productRepository.save(product);
    }

    public void delete(Long id) {
        var product = productRepository.findByIdAndIsActiveTrue(id)
                .orElseThrow(() -> new RuntimeException("Produto não encontrado"));
        product.setIsActive(Boolean.valueOf(false));
        productRepository.save(product);
    }

    public Page<ProductDTO> findAll(Pageable pageable) {
        return productRepository.findAll(pageable).map(productMapper::entityToDTO);
    }
}
