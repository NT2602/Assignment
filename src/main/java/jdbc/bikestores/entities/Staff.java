package jdbc.bikestores.entities;

public class Staff {
    private int staffID;
    private String name;
    private String role;
    private String email;
    private String phone;
    private Integer storeID;

    public int getStaffID() {
        return staffID;
    }

    public String getName() {
        return name;
    }

    public String getRole() {
        return role;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public Integer getStoreID() {
        return storeID;
    }

    public void setStaffID(int staffID) {
        this.staffID = staffID;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setStoreID(Integer storeID) {
        this.storeID = storeID;
    }

    @Override
    public String toString(){
        return String.format("StaffID: %d, Name: %s, Role: %s, Email: %s, Phone: %s, StoreID: %d", getStaffID(), getName(), getRole(), getEmail(), getPhone(), getStoreID());
    }
}
