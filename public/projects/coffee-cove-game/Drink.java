/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package thecoffeecove;

/**
 *
 * @author user
 */

import java.util.ArrayList;

public class Drink {
    
    ArrayList<String> ingredients = new ArrayList<>();
    boolean isMixed = false;

    public void addIngredient(String ingredient) {
        if (!isMixed) {
            ingredients.add(ingredient);
        }
    }

    public void mix() {
        isMixed = true;
    }

    public boolean hasIngredient(String ingredient) {
        return ingredients.contains(ingredient);
    }

    public boolean isReady() {
        return isMixed;
    }

    public String toString() {
        if (ingredients.isEmpty()) return "Empty Cup";
        if (!isMixed) return "Mixing: " + String.join(" + ", ingredients);
        return "Ready: " + String.join(" + ", ingredients);
    }
}