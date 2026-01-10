package com.ddd.domain.product.aggregate;

import com.ddd.domain.product.valueobjects.ProductType;
import com.ddd.domain.shared.valueobjects.Money;
import com.ddd.domain.product.valueobjects.ProductId;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Product {

    private ProductId id;
    private String name;
    private String description;
    private Money price;
    private ProductType productType;
    private boolean active;


}
