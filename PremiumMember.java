public class PremiumMember extends GymMember {
    private final double premiumCharge = 50000;
    public String personalTrainer;
    private boolean isFullPayment;
    private double paidAmount, discountAmount;

    // Constructor
    public PremiumMember(int id, String name, String location, String phone, String email, String gender, String DOB, String membershipStartDate, String personalTrainer) { 
        super(id, name, location, phone, email, gender, DOB, membershipStartDate);
        this.personalTrainer = personalTrainer;
        this.isFullPayment = false;
        this.paidAmount = 0;
        this.discountAmount = 0;

        // Debugging to ensure DOB and membership start date are passed correctly
        if (DOB == null || DOB.isEmpty()) {
            System.out.println("Warning: DOB is empty or null for Premium Member ID " + id);
        }
        if (membershipStartDate == null || membershipStartDate.isEmpty()) {
            System.out.println("Warning: Membership Start Date is empty or null for Premium Member ID " + id);
        }
    }

    @Override
    public void markAttendance() {
        attendance++;
        loyaltyPoints += 10;
    }

    public String payDueAmount(double amount) {
        if (isFullPayment) return "Payment is already completed.";
        if (paidAmount + amount > premiumCharge) return "Exceeds total premium charge.";
        paidAmount += amount;
        isFullPayment = (paidAmount == premiumCharge);
        return "Payment successful. Remaining amount: " + (premiumCharge - paidAmount);
    }

    public void calculateDiscount() {
        if (isFullPayment) {
            discountAmount = premiumCharge * 0.1;
            System.out.println("Discount applied: " + discountAmount);
        } else {
            System.out.println("Full Payment not completed. No discount.");
        }
    }

    public void revertPremiumMember() {
        // Resetting all relevant fields to default values
        resetMember();  // Assuming resetMember() resets attendance, loyaltyPoints, etc. in GymMember
        this.personalTrainer = "";  // Remove trainer assignment
        this.isFullPayment = false;  // Reset full payment status
        this.paidAmount = 0;  // Reset paid amount
        this.discountAmount = 0;  // Reset discount amount

        System.out.println("Premium Member with ID " + this.id + " reverted successfully.");
    }

    @Override
    public void display() {
        super.display();  // Call the superclass display to print common info
        System.out.println("Premium Member Details:");
        System.out.println("Personal Trainer: " + (personalTrainer.isEmpty() ? "None" : personalTrainer));
        System.out.println("Paid Amount: " + paidAmount);
        System.out.println("Full Payment Status: " + (isFullPayment ? "Yes" : "No"));
        System.out.println("Remaining Amount: " + (premiumCharge - paidAmount));
        if (isFullPayment) {
            System.out.println("Discount Amount: " + discountAmount);
        }
    }
}
