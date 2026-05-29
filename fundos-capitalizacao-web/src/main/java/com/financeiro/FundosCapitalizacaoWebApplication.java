package com.financeiro;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EntityScan("com.financeiro.domain.entity")
@EnableJpaRepositories("com.financeiro.domain.repository")
public class FundosCapitalizacaoWebApplication {
    public static void main(String[] args) {
        SpringApplication.run(FundosCapitalizacaoWebApplication.class, args);
    }
}
