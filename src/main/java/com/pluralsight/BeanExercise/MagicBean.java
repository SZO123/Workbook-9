package com.pluralsight.BeanExercise;

import org.springframework.stereotype.Component;

@Component
public class MagicBean {

    private Spell spell;

    public MagicBean(Spell spell) {
        this.spell = spell;
    }

    public void printSpell() {
        System.out.println("Spell: " + spell.getDescription());
    }
}