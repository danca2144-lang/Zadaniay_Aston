package org.example;

public class Cat extends Animal {
    public Cat(String name) {
        super(name);
        countCats++;
    }
    @Override
    public void run(int distance) {
        if (distance <= 200) {
            System.out.println(name + " пробежал " + distance + " м.");
        } else {
            System.out.println(name + " не может пробежать " + distance + " м. (макс. 200 м.)");
        }
    }
    @Override
    public void swim(int distance) {
        System.out.println(name + " не умеет плавать! ");
    }
    private boolean full;
    public void setFull(boolean full) {
        this.full = full;
    }
    public boolean isFull() {
        return this.full;
    }
}
