package br.edu.catolica.ppi.controller;

import br.edu.catolica.ppi.dto.ProductDTO;
import br.edu.catolica.ppi.dto.ResponseDTO;
import br.edu.catolica.ppi.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import static br.edu.catolica.ppi.constants.CustomerConstants.CODE_STATUS_201;

@RestController
@RequestMapping("/api/v1/product")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PostMapping("/create")
    public ResponseEntity<ResponseDTO> create(@Valid @RequestBody ProductDTO dto) {
        productService.create(dto);
        return ResponseEntity.ok(ResponseDTO.builder()
                .statusCode(CODE_STATUS_201)
                .message("Produto cadastrado com sucesso")
                .build());
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<ResponseDTO> update(@PathVariable Long id, @Valid @RequestBody ProductDTO dto) {
        productService.update(id, dto);
        return ResponseEntity.ok(ResponseDTO.builder()
                .statusCode(CODE_STATUS_201)
                .message("Produto atualizado com sucesso")
                .build());
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ResponseDTO> delete(@PathVariable Long id) {
        productService.delete(id);
        return ResponseEntity.ok(ResponseDTO.builder()
                .statusCode(CODE_STATUS_201)
                .message("Produto removido com sucesso")
                .build());
    }

    @GetMapping("/findAll")
    public Page<ProductDTO> findAll(Pageable pageable) {
        return productService.findAll(pageable);
    }
}
