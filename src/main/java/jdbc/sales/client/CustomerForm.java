package jdbc.sales.client;

import jdbc.sales.entities.Customer;

import java.util.Scanner;

public class CustomerForm {
    private  final Scanner sc;

    public CustomerForm(Scanner sc) {
        this.sc = sc;
    }

    public int getId() {
        int id;

        System.out.print("Enter Customer ID: ");
        id = Integer.parseInt(sc.nextLine());
        return id;
    }

    public Customer getCustomer() {
        Customer customer = new Customer();

        System.out.print("Enter Customer Name: ");
        customer.setName(sc.nextLine());

        System.out.print("Enter Customer Contact: ");
        customer.setContact(sc.nextLine());

        System.out.print("Enter Customer Address: ");
        customer.setAddress(sc.nextLine());

        System.out.print("Enter Customer City: ");
        customer.setCity(sc.nextLine());

        System.out.print("Enter Customer PostCode: ");
        customer.setPostCode(sc.nextLine());

        System.out.print("Enter Customer Country: ");
        customer.setCountry(sc.nextLine());

        return customer;
    }
}
