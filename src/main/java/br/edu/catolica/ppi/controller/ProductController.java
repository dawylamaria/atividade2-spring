package br.edu.catolica.ppi.controller;

import br.edu.catolica.ppi.dto.ProductDTO;
import br.edu.catolica.ppi.dto.ResponseDTO;
import br.edu.catolica.ppi.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import static br.edu.catolica.ppi.constants.ProductConstants.*;

@RestController
@RequestMapping("/api/v1/product")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService service;

    @PostMapping("/create")
    public ResponseEntity<ResponseDTO> save(@Valid @RequestBody ProductDTO dto) {
        service.save(dto);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ResponseDTO.builder()
                        .statusCode(CODE_STATUS_201)
                        .message(PRODUCT_CREATED_SUCCESS)
                        .build());
    }

    @GetMapping("/findAll")
    public Page<ProductDTO> findAll(Pageable pageable) {
        return service.findAll(pageable);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<ResponseDTO> update(@PathVariable Long id, @Valid @RequestBody ProductDTO dto) {
        service.update(id, dto);
        return ResponseEntity.ok(ResponseDTO.builder()
                .statusCode(200)
                .message(PRODUCT_UPDATED_SUCCESS)
                .build());
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ResponseDTO> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok(ResponseDTO.builder()
                .statusCode(200)
                .message(PRODUCT_DELETED_SUCCESS)
                .build());
    }
}
