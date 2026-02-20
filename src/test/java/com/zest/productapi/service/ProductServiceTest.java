package com.zest.productapi.service;

import com.zest.productapi.dto.ProductRequest;
import com.zest.productapi.dto.ProductResponse;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
class ProductServiceTest {

    @Autowired
    private ProductService productService;

    @Test
    void createProductTest() {
        ProductRequest req = new ProductRequest();
        req.setProductName("JUnit Product");
        req.setCreatedBy("Tester");

        ProductResponse res = productService.createProduct(req);

        assertNotNull(res.getId());
        assertEquals("JUnit Product", res.getProductName());
    }
}