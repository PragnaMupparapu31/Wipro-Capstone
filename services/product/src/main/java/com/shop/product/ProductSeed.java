package com.shop.product;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ProductSeed {
    @Bean
    ApplicationRunner seedProducts(ProductRepository repo) {
        return args -> {
            List<Product> defaults = List.of(
                new Product("Everyday Ceramic Set", "Home & living", new BigDecimal("2499.00"), "Hand-finished stoneware made for slow mornings and long dinners.", "photo-1490312278390-ab64016e0aa9"),
                new Product("Soft Knit Throw", "Home & living", new BigDecimal("3499.00"), "A breathable cotton blend with a softly textured finish.", "photo-1600369671236-e74521d4b6ad"),
                new Product("Canvas Day Tote", "Accessories", new BigDecimal("1599.00"), "Room for the little things, built to carry the everyday.", "photo-1590874103328-eac38a683ce7"),
                new Product("Amber Glass Bottle", "Wellness", new BigDecimal("899.00"), "Keep your daily rituals close with this durable glass bottle.", "photo-1602143407151-7111542de6e8"),
                new Product("Natural Linen Cushion", "Home & living", new BigDecimal("1899.00"), "Easy, relaxed linen that gets softer with every season.", "photo-1584100936595-c0654b55a2e2"),
                new Product("Sculpted Table Lamp", "Home & living", new BigDecimal("5999.00"), "A warm pool of light with a quietly sculptural silhouette.", "photo-1507473885765-e6ed057f782c"),
                new Product("Weekend Market Basket", "Accessories", new BigDecimal("2499.00"), "Handwoven natural fibers make every trip feel like a getaway.", "photo-1590301157890-4810ed352733"),
                new Product("Calm Ritual Candle", "Wellness", new BigDecimal("1199.00"), "Notes of cedar, bergamot and a little room to breathe.", "photo-1603006905003-be475563bc59"),
                new Product("Olive Stoneware Vase", "Home & living", new BigDecimal("2199.00"), "A softly glazed vase that brings a little texture to open shelves.", "photo-1578500494198-246f612d3b3d"),
                new Product("Washed Linen Duvet", "Home & living", new BigDecimal("8999.00"), "Relaxed, breathable linen bedding made for slower mornings.", "photo-1631049307264-da0ec9d70304"),
                new Product("Oak Serving Board", "Home & living", new BigDecimal("1499.00"), "A solid oak board for everyday prep and an easy shared table.", "photo-1603199506016-b9a594b593c0"),
                new Product("Textured Wool Rug", "Home & living", new BigDecimal("12499.00"), "A naturally textured layer that makes a room feel settled.", "photo-1600166898405-da9535204843"),
                new Product("Everywhere Crossbody", "Accessories", new BigDecimal("3999.00"), "A compact, hands-free bag with room for the essentials.", "photo-1548036328-c9fa89d128fa"),
                new Product("Sunday Reading Glasses", "Accessories", new BigDecimal("2299.00"), "Lightweight frames for one more chapter and a slower evening.", "photo-1511499767150-a48a237f0083"),
                new Product("Daily Ceramic Cup", "Accessories", new BigDecimal("799.00"), "A comfortable everyday cup with a smooth, hand-glazed finish.", "photo-1514228742587-6b1558fcca3d"),
                new Product("Essential Oil Set", "Wellness", new BigDecimal("1899.00"), "Three gentle botanical blends for a calmer daily ritual.", "photo-1608571423902-eed4a5ad8108"),
                new Product("Nourishing Hand Balm", "Wellness", new BigDecimal("599.00"), "A rich, quick-absorbing balm with a soft botanical scent.", "photo-1608248543803-ba4f8c70ae0b"),
                new Product("Rest Easy Eye Mask", "Wellness", new BigDecimal("999.00"), "A soft, breathable eye mask for travel and uninterrupted rest.", "photo-1520206183501-b80df61043c2"),
                new Product("Daily Face Towel Set", "Wellness", new BigDecimal("1499.00"), "A set of plush cotton towels for a more considered start to the day.", "photo-1600369672770-985fd30004eb"),
                new Product("Sandalwood Bath Soak", "Wellness", new BigDecimal("999.00"), "A mineral-rich soak with warm woods and a little time to unwind.", "photo-1608248543803-ba4f8c70ae0b"),
                new Product("Relaxed Cotton Shirt", "Clothing", new BigDecimal("2499.00"), "An easy, breathable cotton shirt with a relaxed everyday fit.", "photo-1598033129183-c4f50c736f10"),
                new Product("Everyday Linen Trousers", "Clothing", new BigDecimal("2999.00"), "Lightweight linen trousers made for slow weekends and sunny days.", "photo-1594633312681-425c7b97ccd1"),
                new Product("Soft Ribbed Sweater", "Clothing", new BigDecimal("3499.00"), "A soft, tactile knit that layers comfortably through the seasons.", "photo-1576566588028-4147f3842f27"),
                new Product("Weekend Canvas Jacket", "Clothing", new BigDecimal("4499.00"), "A sturdy cotton layer with a clean shape for everyday adventures.", "photo-1591047139829-d91aecb6caea")
            );
            Map<String, BigDecimal> legacyPrices = Map.ofEntries(
                Map.entry("Everyday Ceramic Set", new BigDecimal("48.00")), Map.entry("Soft Knit Throw", new BigDecimal("72.00")),
                Map.entry("Canvas Day Tote", new BigDecimal("34.00")), Map.entry("Amber Glass Bottle", new BigDecimal("26.00")),
                Map.entry("Natural Linen Cushion", new BigDecimal("42.00")), Map.entry("Sculpted Table Lamp", new BigDecimal("118.00")),
                Map.entry("Weekend Market Basket", new BigDecimal("58.00")), Map.entry("Calm Ritual Candle", new BigDecimal("32.00")),
                Map.entry("Olive Stoneware Vase", new BigDecimal("46.00")), Map.entry("Washed Linen Duvet", new BigDecimal("164.00")),
                Map.entry("Oak Serving Board", new BigDecimal("39.00")), Map.entry("Textured Wool Rug", new BigDecimal("189.00")),
                Map.entry("Everywhere Crossbody", new BigDecimal("86.00")), Map.entry("Sunday Reading Glasses", new BigDecimal("54.00")),
                Map.entry("Daily Ceramic Cup", new BigDecimal("24.00")), Map.entry("Essential Oil Set", new BigDecimal("38.00")),
                Map.entry("Nourishing Hand Balm", new BigDecimal("18.00")), Map.entry("Rest Easy Eye Mask", new BigDecimal("29.00")),
                Map.entry("Daily Face Towel Set", new BigDecimal("36.00")), Map.entry("Sandalwood Bath Soak", new BigDecimal("28.00")),
                Map.entry("Relaxed Cotton Shirt", new BigDecimal("68.00")), Map.entry("Everyday Linen Trousers", new BigDecimal("84.00")),
                Map.entry("Soft Ribbed Sweater", new BigDecimal("96.00")), Map.entry("Weekend Canvas Jacket", new BigDecimal("112.00"))
            );
            List<Product> missing = new ArrayList<>();
            for (Product product : defaults) {
                Product existing = repo.findByNameIgnoreCase(product.name).orElse(null);
                if (existing == null) {
                    missing.add(product);
                } else {
                    boolean changed = false;
                    BigDecimal legacy = legacyPrices.get(product.name);
                    if (legacy != null && existing.price.compareTo(legacy) == 0) {
                        existing.price = product.price;
                        changed = true;
                    }
                    if ("Everyday Linen Trousers".equals(product.name)
                            && "photo-1506629905607-d9e297d9a8f0".equals(existing.imageUrl)) {
                        existing.imageUrl = product.imageUrl;
                        changed = true;
                    }
                    if (changed) repo.save(existing);
                }
            }
            if (!missing.isEmpty()) repo.saveAll(missing);
        };
    }
}
