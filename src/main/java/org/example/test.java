package org.example;

public class test extends Etuna {
    public String color = "წითელი";
    String policyNumber = "MO/123456/26";
    private int price;

    public void setPrice(int price) {
        this.price = price;
    }
    public int getPrice() {
        return price;
    }
    @Override
    void printTest() {
        System.out.println("შენი ავტომობილის სახელმწიფო ნომერი GS2345");
    }
}
