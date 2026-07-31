package jdbc.sales.client;

import jdbc.sales.dao.CustomerDAO;
import jdbc.sales.dao.EmployeeDAO;
import jdbc.sales.entities.Customer;
import jdbc.sales.entities.Employee;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Scanner;

import static java.sql.DriverManager.getConnection;

public class SalesManament {
    private static Scanner sc;
    private CustomerDAO customerDAO;;
    private CustomerForm customerForm;
    private EmployeeDAO employeeDAO;
    private EmployeeForm employeeForm;

    static final String GET_ALL_CUSTOMERS = "1";
    static final String ADD_NEW_CUSTOMERS = "2";
    static final String UPDATE_CUSTOMER = "3";
    static final String REMOVE_CUSTOMER = "4";
    static final String GET_ALL_EMPLOYEES = "5";
    static final String ADD_NEW_EMPLOYEE = "6";
    static final String UPDATE_EMPLOYEE = "7";
    static final String REMOVE_EMPLOYEE = "8";
    static final String QUIT = "0";

    private void intialize()  throws SQLException {
        sc = new Scanner(System.in);
        Connection conn = getConnection();

        customerDAO = new CustomerDAO(conn);
        employeeDAO = new EmployeeDAO(conn);
        customerForm = new CustomerForm(sc);
        employeeForm = new EmployeeForm(sc);
    }

    public SalesManament() throws SQLException {
        intialize();
    }

    public  static void main(String[] args){
        String choice = "";
        SalesManament management = null;

        do{
            try{
                management = new SalesManament();
                createMenu();
                choice = sc.nextLine();

                switch (choice){
                    case GET_ALL_CUSTOMERS:
                        management.displayALLCustomers();
                        break;
                    case ADD_NEW_CUSTOMERS:
                        management.addCustomer();
                        break;
                    case UPDATE_CUSTOMER:
                        management.updateCustomer();
                        break;
                    case REMOVE_CUSTOMER:
                        management.removeCustomer();
                        break;
                    case GET_ALL_EMPLOYEES:
                        management.displayAllEmployee();
                        break;
                    case ADD_NEW_EMPLOYEE:
                        management.addEmployee();
                        break;
                    case UPDATE_EMPLOYEE:
                        management.updateEmployee();
                        break;
                    case REMOVE_EMPLOYEE:
                        management.removeEmployee();
                        break;
                    default:
                        if(!choice.equals(QUIT)){
                            System.out.println("Invalid choice");
                        }
                }
            }catch (Exception e){
                System.out.println(e.getMessage());
            }
        }while (!choice.equals(QUIT));
    }

    private static  void  createMenu(){
        System.out.println("\n1. Get all customers");
        System.out.println("2. Add new customer");
        System.out.println("3. Update customer");
        System.out.println("4. Remove customer");
        System.out.println("5. Get all employees");
        System.out.println("6. Add new employee");
        System.out.println("7. Change employee information");
        System.out.println("8. Remove employee");
        System.out.println("0. Quit");
        System.out.println("Enter your choice : ");
    }

    private  static Connection getConnection() throws SQLException{
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            String url ="jdbc:mysql://localhost:3306/sales";
            return DriverManager.getConnection(url, "root", "123456");

        } catch (ClassNotFoundException | SQLException e) {
           throw  new SQLException("Can not open conection" + e.getMessage());
        }
    }

    private void displayALLCustomers() throws SQLException {
        ArrayList<Customer> customers = customerDAO.selectAll();

        if (customers == null || customers.isEmpty()){
            System.out.println("No customers found");
            return;
        }
        for (Customer customer : customers){
            System.out.println(customer);
        }
    }

    private void addCustomer() throws SQLException {
        Customer customer = customerForm.getCustomer();

        if (customerDAO.insert(customer)){
            System.out.println("Customer added successfully");
        }else  {
            System.out.println("Customer adding failed");
        }
    }

    private void updateCustomer() throws SQLException {
        int id = customerForm.getId();
        Customer customer = customerForm.getCustomer();

        if(customerDAO.update(id, customer)){
            System.out.println("Customer updated successfully");
        }else  {
            System.out.println("Customer update failed");
        }
    }

    private void removeCustomer() throws SQLException {
        int id = customerForm.getId();

        if(customerDAO.delete(id)){
            System.out.println("Customer deleted successfully");
        } else   {
            System.out.println("Customer deleting failed");
        }
    }

    private void displayAllEmployee() throws SQLException {
        ArrayList<Employee> employees = employeeDAO.selectAll();

        if (employees == null || employees.isEmpty()){
            System.out.println("No employees found");
        }
        for (Employee employee : employees){
            System.out.println(employee);
        }
    }

    private  void addEmployee() throws SQLException {
        Employee employee = employeeForm.getEmployee();
        if (employeeDAO.insert(employee)){
            System.out.println("Employee added successfully");
        } else{
            System.out.println("Employee adding failed");
        }

    }

    private void updateEmployee() throws SQLException {
        int id = customerForm.getId();
        Employee employee = employeeForm.getEmployee();
        if(employeeDAO.update(id,employee)){
            System.out.println("Employee updated successfully");
        }else   {
            System.out.println("Employee update failed");
        }
    }

    private void removeEmployee() throws SQLException {
        int id = customerForm.getId();
        if(employeeDAO.delete(id)){
            System.out.println("Employee deleted successfully");
        } else  {
            System.out.println("Employee deleting failed");
        }
    }

}
