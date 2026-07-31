package jdbc.bikestores.app;

import jdbc.bikestores.dao.StaffDAO;
import jdbc.bikestores.dao.StoreDAO;
import jdbc.bikestores.entities.Staff;
import jdbc.bikestores.entities.Store;
import jdbc.bikestores.exception.*;
import jdbc.bikestores.util.DBConnection;
import jdbc.bikestores.util.StaffValidator;
import jdbc.bikestores.util.StoreValidator;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class Management {

    private final StaffDAO staffDAO;
    private final StoreDAO storeDAO;
    private final Scanner sc;

    public Management(Connection conn) {
        this.staffDAO = new StaffDAO(conn);
        this.storeDAO = new StoreDAO(conn);
        this.sc = new Scanner(System.in);
    }

    // Helper method để đọc số nguyên an toàn, tránh crash ứng dụng khi người dùng nhập chuỗi
    private int readInt() {
        while (true) {
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a number: ");
            }
        }
    }

    // ================= MAIN MENU =================

    public void menu() {
        while (true) {
            System.out.println("""
                    
                    ===== BIKE STORE MANAGEMENT =====
                    1. Staff Management
                    2. Store Management
                    0. Exit
                    """);
            System.out.print("Choose: ");

            int choice = readInt();

            switch (choice) {
                case 1 -> staffMenu();
                case 2 -> storeMenu();
                case 0 -> {
                    System.out.println("Exiting application...");
                    return;
                }
                default -> System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    // ================= STAFF MENU =================

    private void staffMenu() {
        while (true) {
            System.out.println("""
                    
                    ===== STAFF MANAGEMENT =====
                    1. Add Staff
                    2. View All Staff
                    3. Search Staff
                    4. Update Staff
                    5. Delete Staff
                    0. Back
                    """);
            System.out.print("Choose: ");

            int choice = readInt();

            switch (choice) {
                case 1 -> createStaff();
                case 2 -> showAllStaff();
                case 3 -> searchStaff();
                case 4 -> updateStaff();
                case 5 -> deleteStaff();
                case 0 -> {
                    return;
                }
                default -> System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    // ================= CREATE STAFF =================

    private void createStaff() {
        try {
            Staff staff = new Staff();

            System.out.print("Name: ");
            staff.setName(sc.nextLine().trim());

            System.out.print("Role: ");
            staff.setRole(sc.nextLine().trim());

            System.out.print("Email: ");
            staff.setEmail(sc.nextLine().trim());

            System.out.print("Phone: ");
            staff.setPhone(sc.nextLine().trim());

            System.out.print("Store ID: ");
            String storeInput = sc.nextLine().trim();
            if (!storeInput.isEmpty()) {
                staff.setStoreID(Integer.parseInt(storeInput));
            }

            // VALIDATE
            StaffValidator.validateName(staff.getName());
            StaffValidator.validateEmail(staff.getEmail());
            StaffValidator.validatePhone(staff.getPhone());

            // CHECK DUPLICATE
            if (staffDAO.existsEmail(staff.getEmail())) {
                throw new DuplicateStaffException("Email already exists");
            }

            if (staffDAO.existsPhone(staff.getPhone())) {
                throw new DuplicateStaffException("Phone already exists");
            }

            if (staffDAO.addStaff(staff)) {
                System.out.println("Add staff successfully");
            }

        } catch (NumberFormatException e) {
            System.out.println("Error: Store ID must be a valid number.");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ================= READ STAFF =================

    private void showAllStaff() {
        try {
            List<Staff> staffs = staffDAO.getAllStaff();
            if (staffs.isEmpty()) {
                System.out.println("No staff found.");
                return;
            }

            for (Staff s : staffs) {
                System.out.println(s.getStaffID() + " | "
                        + s.getName() + " | "
                        + s.getRole() + " | "
                        + s.getEmail() + " | "
                        + s.getPhone() + " | Store: "
                        + s.getStoreID());
            }
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }

    // ================= SEARCH STAFF =================

    private void searchStaff() {
        try {
            System.out.print("Name keyword: ");
            String name = sc.nextLine().trim();

            System.out.print("Role keyword: ");
            String role = sc.nextLine().trim();

            System.out.print("Store ID (optional): ");
            String store = sc.nextLine().trim();

            Integer storeID = store.isEmpty() ? null : Integer.parseInt(store);

            List<Staff> staffs = staffDAO.searchStaff(name, role, storeID);

            if (staffs.isEmpty()) {
                System.out.println("No matching staff found.");
                return;
            }

            for (Staff s : staffs) {
                System.out.println(s.getStaffID() + " | " + s.getName() + " | " + s.getRole());
            }

        } catch (NumberFormatException e) {
            System.out.println("Error: Store ID must be a valid number.");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ================= UPDATE STAFF =================

    private void updateStaff() {
        try {
            System.out.print("Staff ID: ");
            int id = readInt();

            if (!staffDAO.existsStaff(id)) {
                throw new StaffNotFoundException("Staff does not exist");
            }

            Staff staff = staffDAO.getStaffById(id);

            System.out.print("New name (" + staff.getName() + "): ");
            String name = sc.nextLine().trim();
            if (!name.isEmpty()) {
                staff.setName(name);
            }

            System.out.print("New role (" + staff.getRole() + "): ");
            String role = sc.nextLine().trim();
            if (!role.isEmpty()) {
                staff.setRole(role);
            }

            System.out.print("New email (" + staff.getEmail() + "): ");
            String email = sc.nextLine().trim();
            if (!email.isEmpty()) {
                StaffValidator.validateEmail(email);
                if (!email.equals(staff.getEmail()) && staffDAO.existsEmail(email)) {
                    throw new DuplicateStaffException("Email already exists");
                }
                staff.setEmail(email);
            }

            System.out.print("New phone (" + staff.getPhone() + "): ");
            String phone = sc.nextLine().trim();
            if (!phone.isEmpty()) {
                StaffValidator.validatePhone(phone);
                if (!phone.equals(staff.getPhone()) && staffDAO.existsPhone(phone)) {
                    throw new DuplicateStaffException("Phone already exists");
                }
                staff.setPhone(phone);
            }

            System.out.print("New store ID (" + staff.getStoreID() + "): ");
            String storeInput = sc.nextLine().trim();
            if (!storeInput.isEmpty()) {
                staff.setStoreID(Integer.parseInt(storeInput));
            }

            if (staffDAO.updateStaff(id, staff)) {
                System.out.println("Update staff successfully");
            }

        } catch (NumberFormatException e) {
            System.out.println("Error: Store ID must be a valid number.");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ================= DELETE STAFF =================

    private void deleteStaff() {
        try {
            System.out.print("Staff ID: ");
            int id = readInt();

            if (!staffDAO.existsStaff(id)) {
                throw new StaffNotFoundException("Staff does not exist");
            }

            if (staffDAO.isStaffInUse(id)) {
                throw new StaffInUseException("Cannot delete staff linked to records");
            }

            if (staffDAO.deleteStaff(id)) {
                System.out.println("Delete staff successfully");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ================= STORE MENU =================

    private void storeMenu() {
        while (true) {
            System.out.println("""
                    
                    ===== STORE MANAGEMENT =====
                    1. Add Store
                    2. View All Stores
                    3. Search Store
                    4. Update Store
                    5. Delete Store
                    0. Back
                    """);
            System.out.print("Choose: ");

            int choice = readInt();

            switch (choice) {
                case 1 -> createStore();
                case 2 -> showAllStore();
                case 3 -> searchStore();
                case 4 -> updateStore();
                case 5 -> deleteStore();
                case 0 -> {
                    return;
                }
                default -> System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    // ================= CREATE STORE =================

    private void createStore() {
        try {
            Store store = new Store();

            System.out.print("Store name: ");
            store.setName(sc.nextLine().trim());

            System.out.print("Address: ");
            store.setAddress(sc.nextLine().trim());

            System.out.print("Phone: ");
            store.setPhone(sc.nextLine().trim());

            StoreValidator.validateName(store.getName());
            StoreValidator.validatePhone(store.getPhone());

            if (storeDAO.existsStoreName(store.getName())) {
                throw new DuplicateStoreException("Store name already exists");
            }

            if (storeDAO.addStore(store)) {
                System.out.println("Add store successfully");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ================= READ STORE =================

    private void showAllStore() {
        try {
            List<Store> stores = storeDAO.getAllStore();
            if (stores.isEmpty()) {
                System.out.println("No stores found.");
                return;
            }

            for (Store s : stores) {
                System.out.println(s.getStoreID() + " | "
                        + s.getName() + " | "
                        + s.getAddress() + " | "
                        + s.getPhone());
            }
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }

    // ================= SEARCH STORE =================

    private void searchStore() {
        try {
            System.out.print("Keyword: ");
            String keyword = sc.nextLine().trim();

            List<Store> stores = storeDAO.searchStore(keyword);
            if (stores.isEmpty()) {
                System.out.println("No matching stores found.");
                return;
            }

            for (Store s : stores) {
                System.out.println(s.getStoreID() + " | "
                        + s.getName() + " | "
                        + s.getAddress() + " | "
                        + s.getPhone());
            }
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }

    // ================= UPDATE STORE =================

    private void updateStore() {
        try {
            System.out.print("Store ID: ");
            int id = readInt();

            if (!storeDAO.existsStore(id)) {
                throw new StoreNotFoundException("Store does not exist");
            }

            Store store = storeDAO.getStoreById(id);

            System.out.print("New name (" + store.getName() + "): ");
            String name = sc.nextLine().trim();
            if (!name.isEmpty()) {
                StoreValidator.validateName(name);
                if (!name.equals(store.getName()) && storeDAO.existsStoreName(name)) {
                    throw new DuplicateStoreException("Store name already exists");
                }
                store.setName(name);
            }

            System.out.print("New address (" + store.getAddress() + "): ");
            String address = sc.nextLine().trim();
            if (!address.isEmpty()) {
                store.setAddress(address);
            }

            System.out.print("New phone (" + store.getPhone() + "): ");
            String phone = sc.nextLine().trim();
            if (!phone.isEmpty()) {
                StoreValidator.validatePhone(phone);
                if (!phone.equals(store.getPhone()) && storeDAO.existsPhone(phone)) {
                    throw new DuplicateStoreException("Phone already exists");
                }
                store.setPhone(phone);
            }

            if (storeDAO.updateStore(store)) {
                System.out.println("Update store successfully");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ================= DELETE STORE =================

    private void deleteStore() {
        try {
            System.out.print("Store ID: ");
            int id = readInt();

            if (!storeDAO.existsStore(id)) {
                throw new StoreNotFoundException("Store does not exist");
            }

            if (storeDAO.isStoreInUse(id)) {
                throw new StoreInUseException("Cannot delete store with existing staff or stock");
            }

            if (storeDAO.deleteStore(id)) {
                System.out.println("Delete store successfully");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ================= MAIN METHOD =================

    public static void main(String[] args) {
        try (Connection conn = DBConnection.getConnection()) {
            if (conn != null) {
                System.out.println("Database connected successfully");
                Management management = new Management(conn);
                management.menu();
            }
        } catch (Exception e) {
            System.out.println("Program error: " + e.getMessage());
        }
    }
}