package mvc_project.model;

public class Customer {
    private int id;
    private String fullName;
    private String email;
    private String phoneNumber;
    private boolean isDeleted;
    private String dob;

    // Constructor
    public Customer(int id, String fullName, String email, String phoneNumber, boolean isDeleted,String dob) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.isDeleted = isDeleted;
        this.dob = dob;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void setDeleted(boolean deleted) {
        isDeleted = deleted;
    }

    public void setDob(String dob) {
        this.dob = dob;
    }

    public String getFullName() {
        return fullName;
    }

    public String getEmail() {
        return email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }
    public Integer getId() {
        return id;
    }
    public String getDob() {
        return dob;
    }
}
