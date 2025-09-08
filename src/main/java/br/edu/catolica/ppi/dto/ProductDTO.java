package br.edu.catolica.ppi.dto;

import jakarta.validation.constraints.*;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class ProductDTO {

    private Long id;

    @NotBlank(message = "Descrição é obrigatória")
    @Size(min = 3, max = 120, message = "Descrição deve ter entre 3 e 120 caracteres")
    private String description;

    @NotNull(message = "Preço é obrigatório")
    @DecimalMin(value = "0.01", message = "Preço deve ser maior que zero")
    private BigDecimal price;

    @NotBlank(message = "Fabricante é obrigatório")
    @Size(min = 2, max = 60, message = "Fabricante deve ter entre 2 e 60 caracteres")
    private String maker;
}
