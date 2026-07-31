package jdbc.bikestores.form;

import jdbc.bikestores.entities.Staff;
import jdbc.sales.entities.Customer;

import java.util.Scanner;

public class StaffForm {
    private final Scanner sc ;

    public StaffForm(Scanner sc) {
        this.sc = sc;
    }

    public int getId() {
        int id;

        System.out.print("Enter Staff ID: ");
        id = Integer.parseInt(sc.nextLine());
        return id;
    }

    public Staff getStaff() {
        Staff staff = new Staff();
        System.out.print("Enter Staff Name: ");
        staff.setName(sc.nextLine());

        System.out.print("Enter Staff role: ");
        staff.setRole(sc.nextLine());

        System.out.print("Enter Staff email: ");
        staff.setEmail(sc.nextLine());

        System.out.print("Enter Staff phone: ");
        staff.setPhone(sc.nextLine());

        System.out.print("Enter Staff storeID: ");
        staff.setStoreID(sc.nextInt());

        return staff;
    }
}
