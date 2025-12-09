package com.pluralsight.BeanExercise;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component("greenBean")
public class GreenBean extends Bean {

    public GreenBean(@Value("${green.bean.recipe}") String recipe) {
        super(recipe);
    }
}