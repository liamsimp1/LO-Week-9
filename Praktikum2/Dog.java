package Praktikum2;

public class Dog extends Animal implements Swimable{
    public Dog(String name){
        super(name);
    }
    
    public void makeSound(){
        System.out.println("woof woof");
    }

    public void swim(){
        System.out.println("Aku bisa berenang");
    }
}
