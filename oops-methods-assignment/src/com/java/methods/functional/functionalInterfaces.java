package com.java.methods.functional;

import com.java.methods.model.Customer;

import java.util.function.Consumer;
import java.util.function.Predicate;

public class functionalInterfaces {
    public static void main(String[] args) {
        //predicate

        Predicate<String> minLength = (String str) -> str.length() >= 5;
        System.out.println(minLength.test("Sandeep"));

        //consumer

        Customer customer = new Customer();

        customer.setId(101);
        customer.setName("Sandeep");
        customer.setAddress("Ecil, Hyderabad");
        customer.setPhoneNumber("8008835533");
        customer.setEmail("tumusandeep0000@gmail.com");

        Consumer<Customer> printCustomer = (customer1) -> {
            System.out.println("ID: " + customer.getId());
            System.out.println("Name: " + customer.getName());
            System.out.println("Address: " + customer.getAddress());
            System.out.println("PhoneNumber: " + customer.getPhoneNumber());
            System.out.println("email: " + customer.getEmail());
        };
         printCustomer.accept(customer);


    }
}
