package com.david.EE_Uppgifter_Lektion4.product.exception;

public class ProductNotFoundException extends RuntimeException {

    public ProductNotFoundException (String name) {

        super(
                """
                Product with name %s was not found
                """.formatted(name)
        );
    }


}
