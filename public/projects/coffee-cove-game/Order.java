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

public class Order {
    
    ArrayList<String> required = new ArrayList<>();

    public Order(String... ingredients) {
        for (String i : ingredients) {
            required.add(i);
        }
    }

    public boolean matches(Drink drink) {
        for (String r : required) {
            if (!drink.hasIngredient(r)) return false;
        }
        return required.size() == drink.ingredients.size();
    }

    public String toString() {
        return "Order: " + String.join(", ", required);
    }
}