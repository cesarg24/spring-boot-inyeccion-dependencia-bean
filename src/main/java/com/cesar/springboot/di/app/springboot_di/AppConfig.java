package com.cesar.springboot.di.app.springboot_di;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.PropertySource;

import com.cesar.springboot.di.app.springboot_di.repositories.IProductoRepository;
import com.cesar.springboot.di.app.springboot_di.repositories.ProductoRepositoryImpl;

@Configuration
@PropertySource("classpath:config.properties")
public class AppConfig {

    @Primary
    @Bean
    IProductoRepository productoRepositoryImpl(){
        return new ProductoRepositoryImpl();
    }
}
