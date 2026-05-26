package com.java.methods.anonymous;

public class Main {
    public static void main(String[] args) {
        Greeting greeting = new Greeting() {
            @Override
            public void greet() {
            System.out.println("Hello how are you!!");
            }

            @Override
            public void greet(String msg) {
                System.out.println(msg);
            }
        };

        greeting.greet();
        greeting.greet("Hello how are you!!");
    }
}
