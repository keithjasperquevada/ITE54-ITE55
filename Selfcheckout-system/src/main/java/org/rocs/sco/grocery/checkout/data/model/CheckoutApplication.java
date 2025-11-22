package org.rocs.sco.grocery.checkout.data.model;

import java.sql.Connection;
import java.util.Scanner;

public class CheckoutApplication {
    public static void main(String[] args) {

        System.out.println("Item List");
        List<Item> items = itemDao.findAll();
        items.stream().forEach(i -> System.out.println(i));

        System.out.println("Customer List");
        List<Customer> customers = customerDao.findAll();
        customers.stream().forEach(i -> System.out.println(i));

    }
}
