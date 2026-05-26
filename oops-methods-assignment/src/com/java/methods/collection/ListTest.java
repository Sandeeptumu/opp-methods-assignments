package com.java.methods.collection;

import com.java.methods.model.Customer;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class ListTest {
    public static void main(String[] args) {
        List<Customer> customers = new LinkedList<>();

        Customer customer1 = new Customer();
        customer1.setId(10)
                .setEmail("tumusandeep0000@gmail.com")
                .setName("Sandeep")
                .setAddress("Ecil")
                .setPhoneNumber("8008835533");

        Customer customer2 = new Customer();
        customer2.setId(11)
                .setEmail("Sanjay0000@gmail.com")
                .setName("Sanjay")
                .setAddress("Hyderabad")
                .setPhoneNumber("8790899037");

        Customer customer3 = new Customer();
        customer3.setId(12)
                .setEmail("Vishal000@gmail.com")
                .setName("vishal")
                .setAddress("Kesara")
                .setPhoneNumber("8096766073");

        Customer customer4 = new Customer();
        customer4.setId(11)
                .setEmail("Sanjay0000@gmail.com")
                .setName("Sanjay")
                .setAddress("Hyderabad")
                .setPhoneNumber("8790899037");

        customers.add(customer1);
        customers.add(customer2);
        customers.add(customer3);
        customers.add(customer4);
        System.out.println(customers);
        System.out.println(customers.size());
        System.out.println(customers.get(0));

        for (Customer customer: customers){
            System.out.println(customer.getEmail());
        }

        List<String> email = new ArrayList<>();
        for (Customer customer : customers ){
            email.add(customer.getEmail());
        }
        System.out.println(email);
    }
}
