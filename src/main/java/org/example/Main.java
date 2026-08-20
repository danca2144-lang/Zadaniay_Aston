package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Cat[] cats = {new Cat("Барсик"), new Cat("Мурзик")};
        Dog[] dogs = {new Dog("Бобик"), new Dog("Рекс")};

        Bowl bowl = new Bowl(15);

        for (Cat cat : cats) {
            bowl.eat(cat, 10);
        }
        for (Cat cat : cats) {
            System.out.println(cat.name + " сыт: " + cat.isFull());
        }

        System.out.println("--- Тестирование дейтвий---");
        for (
                Cat cat : cats) {
            cat.run(150);
            cat.run(300);
            cat.swim(5);
        }
        for (
                Dog dog : dogs) {
            dog.run(400);
            dog.run(600);
            dog.swim(8);
            dog.swim(15);
        }
    }
}



