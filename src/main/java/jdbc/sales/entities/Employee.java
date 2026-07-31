package jdbc.sales.entities;

public class Employee {
    private int id;
    private String firstName;
    private String lastName;
    private String birthdate;
    private int supervisor;


    public int getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getBirthdate() {
        return birthdate;
    }

    public int getSupervisor() {
        return supervisor;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setBirthdate(String birthdate) {
        this.birthdate = birthdate;
    }

    public void setSupervisor(int supervisor) {
        this.supervisor = supervisor;
    }

    @Override
    public String toString() {
        return String.format("ID: %d, Employee Name: %s %s, BirthDate: %s, Supervisor: %d", getId(),getLastName(), getFirstName(),getBirthdate(),getSupervisor());
    }
}
