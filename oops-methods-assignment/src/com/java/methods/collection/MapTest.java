package com.java.methods.collection;

import com.java.methods.comparator.CustomerIdAscComparator;
import com.java.methods.inheritance.Product;
import com.java.methods.model.Customer;

import java.util.*;

public class MapTest {
    public static void main(String[] args) {
        Map<Integer, Customer> customerMap = new TreeMap<>();

        Customer customer1 = new com.java.methods.model.Customer();
        customer1.setId(10)
                .setEmail("tumusandeep0000@gmail.com")
                .setName("Sandeep")
                .setAddress("Ecil")
                .setPhoneNumber("8008835533");

        Customer customer2 = new com.java.methods.model.Customer();
        customer2.setId(11)
                .setEmail("Sanjay0000@gmail.com")
                .setName("Sanjay")
                .setAddress("Hyderabad")
                .setPhoneNumber("8790899037");

        Customer customer3 = new com.java.methods.model.Customer();
        customer3.setId(12)
                .setEmail("Vishal000@gmail.com")
                .setName("vishal")
                .setAddress("Kesara")
                .setPhoneNumber("8096766073");

        Customer customer4 = new com.java.methods.model.Customer();
        customer4.setId(9)
                .setEmail("Sanjay10000@gmail.com")
                .setName("Sanjay1")
                .setAddress("Hyderabad")
                .setPhoneNumber("8790899037");

        customerMap.put(customer1.getId(),customer1);
        customerMap.put(customer2.getId(),customer2);
        customerMap.put(customer3.getId(),customer3);
        customerMap.put(customer4.getId(),customer4);
        System.out.println(customerMap);

        System.out.println("----Customer Email Details----");
        for (Customer customer : customerMap.values()){
            System.out.println(customer.getEmail());
        }

        for (Integer id : customerMap.keySet()){
            System.out.println(customerMap.get(id));
        }

        Set<Map.Entry<Integer, Customer>> entries = customerMap.entrySet();
        Iterator<Map.Entry<Integer,Customer>> iterator = entries.iterator();
        while (iterator.hasNext()){
            Map.Entry<Integer,Customer>entry = iterator.next();
            System.out.println(entry.getKey() + " : " +entry.getValue());
        }

        Map<Customer, List<Product>> customerProductMap= new TreeMap<>(new CustomerIdAscComparator());


    }
}
