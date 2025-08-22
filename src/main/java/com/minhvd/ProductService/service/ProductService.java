package com.minhvd.ProductService.service;

import com.minhvd.ProductService.model.ProductRequest;
import com.minhvd.ProductService.model.ProductResponse;

public interface ProductService {
    Long addProduct(ProductRequest productRequest);

    ProductResponse getProductById(long productId);
}
