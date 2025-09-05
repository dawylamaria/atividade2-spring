package br.edu.catolica.ppi.controller;

import br.edu.catolica.ppi.dto.CustomerDTO;
import br.edu.catolica.ppi.dto.ResponseDTO;
import br.edu.catolica.ppi.service.CustomerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import static br.edu.catolica.ppi.constants.CustomerConstants.CODE_STATUS_201;
import static br.edu.catolica.ppi.constants.CustomerConstants.CUSTOMER_MESSAGE_CREATED_201;

@RestController
@RequestMapping("/api/v1/customer")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService customerService;

    @PostMapping("/create")
    public ResponseEntity<ResponseDTO> save(@Valid @RequestBody CustomerDTO customerDTO) {
        customerService.save(customerDTO);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ResponseDTO.builder()
                        .statusCode(CODE_STATUS_201)
                        .message(CUSTOMER_MESSAGE_CREATED_201)
                        .build());
    }

    @GetMapping("/findAll")
    public Page<CustomerDTO> findAll(Pageable pageable) {
        return customerService.findAll(pageable);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<ResponseDTO> update(@PathVariable Long id, @Valid @RequestBody CustomerDTO customerDTO) {
        customerService.update(id, customerDTO);
        return ResponseEntity.ok(ResponseDTO.builder()
                .statusCode(CODE_STATUS_201)
                .message("Customer atualizado com sucesso!")
                .build());
    }

    @PutMapping("/toggleActive/{id}")
    public ResponseEntity<ResponseDTO> toggleActive(@PathVariable Long id, @RequestParam boolean active) {
        customerService.toggleActive(id, active);
        String msg = active ? "Customer ativado com sucesso!" : "Customer desativado com sucesso!";
        return ResponseEntity.ok(ResponseDTO.builder()
                .statusCode(CODE_STATUS_201)
                .message(msg)
                .build());
    }



}
