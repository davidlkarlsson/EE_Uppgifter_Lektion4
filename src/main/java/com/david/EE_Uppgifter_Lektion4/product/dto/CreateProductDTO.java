package com.david.EE_Uppgifter_Lektion4.product.dto;


import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record CreateProductDTO(

        @NotBlank(message = "Must not be blank and without whitespaces")
        @Size(min = 2, max = 255, message = "Must contain at least 2-255 chars")
        String name,

        @NotNull(message = "Price must contain a number")
        @DecimalMin(value = "0.01", inclusive = true, message = "Price must be at least 0.01")
        BigDecimal price
) {
}
