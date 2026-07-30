package com.example.store.config;

import com.example.store.model.Product;
import com.example.store.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class DataSeeder implements CommandLineRunner {

    private final ProductRepository productRepository;

    public DataSeeder(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public void run(String... args) {
        if (productRepository.count() > 0) {
            return; // already seeded, don't duplicate on restart
        }

        productRepository.save(new Product("Classic White Shirt", "100% cotton, tailored fit formal shirt.", new BigDecimal("2499"), "Men", "https://picsum.photos/seed/shirt1/500/600", 25));
        productRepository.save(new Product("Denim Jacket", "Vintage-wash denim jacket with button front.", new BigDecimal("4999"), "Men", "https://picsum.photos/seed/jacket1/500/600", 15));
        productRepository.save(new Product("Slim Fit Chinos", "Comfortable stretch chinos for everyday wear.", new BigDecimal("3299"), "Men", "https://picsum.photos/seed/chinos1/500/600", 30));
        productRepository.save(new Product("Graphic T-Shirt", "Soft cotton tee with minimalist print.", new BigDecimal("1499"), "Men", "https://picsum.photos/seed/tshirt1/500/600", 40));

        productRepository.save(new Product("Floral Summer Dress", "Lightweight flowy dress, perfect for summer.", new BigDecimal("3799"), "Women", "https://picsum.photos/seed/dress1/500/600", 20));
        productRepository.save(new Product("High-Waist Jeans", "Stretch denim with a flattering high-waist cut.", new BigDecimal("3499"), "Women", "https://picsum.photos/seed/jeans1/500/600", 22));
        productRepository.save(new Product("Silk Blouse", "Elegant silk-blend blouse for office or evening.", new BigDecimal("2999"), "Women", "https://picsum.photos/seed/blouse1/500/600", 18));
        productRepository.save(new Product("Cropped Cardigan", "Cozy knit cardigan, cropped length.", new BigDecimal("2599"), "Women", "https://picsum.photos/seed/cardigan1/500/600", 26));

        productRepository.save(new Product("Kids Hoodie", "Warm fleece hoodie with fun print.", new BigDecimal("1899"), "Kids", "https://picsum.photos/seed/hoodie1/500/600", 35));
        productRepository.save(new Product("Kids Cotton Shorts Set", "Breathable 2-piece shorts and tee set.", new BigDecimal("1599"), "Kids", "https://picsum.photos/seed/kidsset1/500/600", 28));

        productRepository.save(new Product("Leather Belt", "Genuine leather belt with classic buckle.", new BigDecimal("1299"), "Accessories", "https://picsum.photos/seed/belt1/500/600", 50));
        productRepository.save(new Product("Aviator Sunglasses", "UV-protected classic aviator sunglasses.", new BigDecimal("1799"), "Accessories", "https://picsum.photos/seed/sunglasses1/500/600", 33));
        productRepository.save(new Product("Canvas Tote Bag", "Durable everyday canvas tote.", new BigDecimal("999"), "Accessories", "https://picsum.photos/seed/tote1/500/600", 45));
        productRepository.save(new Product("Wool Beanie", "Soft wool-blend beanie for cold days.", new BigDecimal("899"), "Accessories", "https://picsum.photos/seed/beanie1/500/600", 38));
    }
}
