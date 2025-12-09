package com.pluralsight.BeanExercise;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class BeanSoup {
    private final Bean bean;

    public BeanSoup(@Qualifier("magicBean") Bean bean) {
        this.bean = bean;
        System.out.println("BeanSoup using recipe: " + bean.getRecipe());
    }
}