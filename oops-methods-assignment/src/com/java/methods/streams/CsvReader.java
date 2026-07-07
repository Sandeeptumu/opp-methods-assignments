package com.java.methods.streams;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class CsvReader {
    public List<Product> getProductsFromCsv() throws IOException {
        File file = new File("/Users/tumusandeep/Documents/customers1.csv");
        BufferedReader br = new BufferedReader(new FileReader(file));
        br.readLine();
        br.readLine();
        String productData = br.readLine();
        List<Product> products = new ArrayList<>();
        while (productData != null) {
//            System.out.println(productData);
            String[] data = productData.split(",");
            Product product = new Product();
            product.setId(Integer.parseInt(data[0]));
            product.setName(data[1]);
            product.setEmail(data[2]);
            product.setPassWord(data[3]);
            product.setPhoneNumber(Long.parseLong(data[4]));
            product.setAge(Short.parseShort(data[5]));
            product.setGender(data[6]);
            product.setStatus(Boolean.parseBoolean(data[7]));
            product.setMemberShip(data[8]);

            products.add(product);
            productData = br.readLine();
            ;
        }
        return products;
    }

}
