package com.cea.hexagonal.config;

import com.cea.hexagonal.adapter.database.ComputadorRepositoryAdapter;
import com.cea.hexagonal.service.ComputadorService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfig {

    @Bean
    public ComputadorService computadorService(ComputadorRepositoryAdapter adapter) {
        return new ComputadorService(adapter);
    }
}
