package com.java.methods.streams;

import java.io.IOException;
import java.util.List;

public class Main {
    public static void main(String[] args) throws IOException {
        CsvReader csvReader = new CsvReader();
        List<Product> products = csvReader.getProductsFromCsv();

        for(Product product : products){
            System.out.println(product);
        }
    }
}