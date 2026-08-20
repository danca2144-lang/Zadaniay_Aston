package org.example;

public class Bowl {
    private int foodAmount;

    public Bowl(int foodAmount) {
        this.foodAmount = foodAmount;
    }

    public void eat(Cat cat, int amount) {
        if (amount <= foodAmount) {
            foodAmount -= amount;
            cat.setFull(true);
            System.out.println(cat.name + " поел " + amount + " ед. еды");
        } else {
            System.out.println(cat.name + " не смог поесть (мало еды).");
        }
    }
    public void addFood(int amount) {
        foodAmount += amount;
    }
}
