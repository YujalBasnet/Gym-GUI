abstract class GymMember {
    protected int id;
    protected String DOB, name, location, phone, email, gender, membershipStartDate;
    protected int attendance;
    protected double loyaltyPoints;
    protected boolean activeStatus;
    protected boolean isReverted; // Flag to indicate if member is reverted

    public GymMember(int id, String name, String location, String phone, String email, String gender, String DOB, String membershipStartDate) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.phone = phone;
        this.email = email;
        this.gender = gender;
        this.DOB = DOB;
        this.membershipStartDate = membershipStartDate;
        this.attendance = 0;
        this.loyaltyPoints = 0;
        this.activeStatus = false;
        this.isReverted = false; // Initially, member is not reverted
    }

    // Abstract method for marking attendance
    public abstract void markAttendance();

    // Method to activate a member
    public void activate() {
        this.activeStatus = true;
    }

    // Method to deactivate a member
    public void deactivate() {
        this.activeStatus = false;
    }

    // Reset member details
    public void resetMember() {
        this.activeStatus = false;
        this.attendance = 0;
        this.loyaltyPoints = 0;
    }
    public int getId() {
        return id;
    }

    // Mark the member as reverted
    public void markAsReverted() {
        this.isReverted = true;  // Set the flag to true when reverted
    }

    // Check if the member is reverted
    public boolean marksAsReverted() {
        return this.isReverted;
    }

    // Display member details
    public void display() {
        System.out.println("ID: " + id + " Name: " + name + " Location: " + location + " Phone: " + phone + " Email: " + email +
                " Gender: " + gender + " DOB: " + DOB + " Membership Start Date: " + membershipStartDate +
                " Attendance: " + attendance + " Loyalty Points: " + loyaltyPoints + " Active Status: " + activeStatus);
    }
}
