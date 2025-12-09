package com.pluralsight.BeanExercise;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfig {

    @Bean
    public Spell spell() {
        return new Spell("Fireball");
    }
}