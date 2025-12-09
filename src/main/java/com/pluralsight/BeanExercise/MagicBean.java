package com.pluralsight.BeanExercise;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component("magicBean")
public class MagicBean extends Bean {

    public MagicBean(@Value("${magic.bean.recipe}") String recipe) {
        super(recipe);
    }

    public void printSpell() {
        System.out.println("Spell: " + getRecipe());
    }
}