package com.java.methods.functional;

public class Main {
    public static void main(String[] args) {
//        Greeting greeting = new Greeting() {
//            @Override
//            public void greet() {
//                System.out.println("Hello how are you!!");
//            }
//        };

        Greeting greeting  = (msg, name) -> System.out.println(msg + " , " +name);
        greeting.greet("Hello how are you!!","Sandeep");
    }
}
