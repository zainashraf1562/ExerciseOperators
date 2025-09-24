package com.pluralsight;

public class Reciept {
    public static void main(String[] args) {
        String item = "Basketball";
        int quantity = 2;
        double itemPrice = 99.99;
        double total = quantity * itemPrice;


        System.out.println("You bought " + quantity + " " + item + " for $" + total);

    }
}