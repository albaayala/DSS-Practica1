package com.alba.dss.practica1.config;

import com.alba.dss.practica1.model.Product;
import com.alba.dss.practica1.model.Store;
import com.alba.dss.practica1.repository.ProductRepo;
import com.alba.dss.practica1.repository.StoreRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner initData(
            ProductRepo productRepository,
            StoreRepository storeRepository) {

        return args -> {

            // Productos
            if (productRepository.count() == 0) {

                Product p1 = new Product();
                p1.setName("Portatil");
                p1.setPrice(1000);

                Product p2 = new Product();
                p2.setName("Ratón");
                p2.setPrice(25);

                productRepository.save(p1);
                productRepository.save(p2);
            }

            // Almacenes
            if (storeRepository.count() == 0) {

                Store s1 = new Store(
                        "Almacén Centro",
                        37.1773,
                        -3.5986
                );

                Store s2 = new Store(
                        "Almacén Norte",
                        37.1882,
                        -3.6067
                );

                Store s3 = new Store(
                        "Almacén Sur",
                        37.1635,
                        -3.5980
                );

                storeRepository.save(s1);
                storeRepository.save(s2);
                storeRepository.save(s3);
            }
        };
    }
}