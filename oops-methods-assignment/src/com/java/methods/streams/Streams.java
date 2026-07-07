package com.java.methods.streams;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Streams {
    public static void main(String[] args) throws IOException {

        CsvReader csvReader = new CsvReader();
        List<Product> products = csvReader.getProductsFromCsv();

        List<Product> filteredProducts = new ArrayList<>();
        for(Product product : products){
            if(product.getAge()>= 30 && product.getAge()<= 90){
                filteredProducts.add(product);
            }
        }

        System.out.println("Using Streams");
        List<Product> filterProducts1 = products.stream()
                .filter(product -> product.getAge()>= 30 && product.getAge()<= 90)
                .toList();
        System.out.println(filterProducts1);
    }
}
