package jdbc.bikestores.form;

public class UpdateStaffForm {

    private int staffID;
    private String name;
    private String role;
    private String email;
    private String phone;
    private Integer storeID;

    public UpdateStaffForm() {
    }

    public UpdateStaffForm(int staffID,
                           String name,
                           String role,
                           String email,
                           String phone,
                           Integer storeID) {

        this.staffID = staffID;
        this.name = name;
        this.role = role;
        this.email = email;
        this.phone = phone;
        this.storeID = storeID;
    }

    public int getStaffID() {
        return staffID;
    }

    public void setStaffID(int staffID) {
        this.staffID = staffID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public Integer getStoreID() {
        return storeID;
    }

    public void setStoreID(Integer storeID) {
        this.storeID = storeID;
    }
}
