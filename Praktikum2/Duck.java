package Praktikum2;

public class Duck extends Animal implements Flyable, Swimable{
    public Duck(String name){
        super(name);
    }
    
    public void makeSound(){
        System.out.println("kwek kwek kwek");
    }

    public void fly(){
        System.out.println("Ak bisa terbang");
    }

    public void swim(){
        System.out.println("Aku juga bisa berenang");
    }
}
