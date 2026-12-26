package com.shop.product;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import java.math.BigDecimal;
import java.util.List;
import org.junit.jupiter.api.Test;

class ProductControllerTest {
    private final ProductRepository repository = mock(ProductRepository.class);
    private final ProductReviewRepository reviews = mock(ProductReviewRepository.class);
    private final ProductController controller = new ProductController(repository, reviews);

    @Test void filtersSearchAndCategoryWithoutReturningInactiveProducts() {
        Product mug = new Product("Ceramic Set", "Home & living", new BigDecimal("48.00"), "Hand-finished stoneware", "mug.jpg");
        Product tote = new Product("Canvas Tote", "Accessories", new BigDecimal("34.00"), "Everyday carry", "tote.jpg");
        when(repository.findByActiveTrue()).thenReturn(List.of(mug, tote));

        var result = controller.list("ceramic", "Home & living");

        assertEquals(1, result.size());
        assertEquals("Ceramic Set", result.get(0).name);
    }

    @Test void calculatesRunningReviewAverage() {
        Product product = new Product("Ceramic Set", "Home & living", new BigDecimal("48.00"), "Stoneware", "mug.jpg");
        product.rating = 4.0;
        product.reviewCount = 1;
        when(repository.findById(7L)).thenReturn(java.util.Optional.of(product));
        when(repository.save(any(Product.class))).thenAnswer(call -> call.getArgument(0));

        var result = controller.review(7L, new ProductController.ReviewRequest(5, "Lovely finish"), "customer@example.com");

        assertEquals(4.5, result.get("rating"));
        assertEquals(2, result.get("reviewCount"));
        verify(repository).save(product);
        verify(reviews).save(any(ProductReview.class));
    }
}
