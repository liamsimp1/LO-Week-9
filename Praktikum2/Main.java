package Praktikum2;

public class Main {
    public static void main(String[] args) {
        Dog d = new Dog("Siti");
        Duck kwek = new Duck("Alma");

        d.swim();
        kwek.swim();
        d.makeSound();
        kwek.makeSound();
    }
}
