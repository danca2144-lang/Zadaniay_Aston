package lesson_3.example;

public class Lesson_3 {
Product[] productsArray = new Product[5];
productsArray[0] = new Product("Sumsung S11 Ultra", "07.04.2014", "Samsung Corp.", "Korea", 5000, true);
productsArray[1] = new Product("iPhone 4s", "15.03.2015", "Apple Inc.", "China", 8000, true);
productsArray[2] = new Product("Xiaomi Redmi 10", "07.03.2014", "Xiaomi", "China", 2500, true);
productsArray[3] = new Product("Huawei 40", "22.09.2016", "Huawei", "China", 4000, false);
productsArray[4] = new Product("Google Pixel 4", "01.06.2017", "Google", "USA", 5000, false);
for (Product product : productsArray) {
    product.printInfo();
    System.out.println("--------------------");
    }
}
