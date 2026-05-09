package org.example;
//ეს არის მეოთხე ამოცანა
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        test object1 = new test();
        object1.printTest();
        object1.printFirsName(" " + "AUDI Q8");
        object1.setPrice(1000);
        System.out.println("ფერი: " + object1.color);
        System.out.println("პოლისის ნომერი: " + object1.policyNumber);
        System.out.println("წლიური პრემია: " + object1.getPrice());
    }
}