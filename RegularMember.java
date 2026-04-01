public class RegularMember extends GymMember {
    private final int attendanceLimit = 30;
    private boolean isEligibleForUpgrade;
    public String removalReason, referralSource, plan;
    private double price;

    public RegularMember(int id, String name, String location, String phone, String email, String gender, String DOB, String membershipStartDate, String referralSource) {
        super(id, name, location, phone, email, gender, DOB, membershipStartDate);
        this.isEligibleForUpgrade = false;
        this.plan = "basic";
        this.price = 6500;
        this.referralSource = referralSource;
        this.removalReason = "";
    }

    @Override
    public void markAttendance() {
        attendance++;
        loyaltyPoints += 5;
        if (attendance >= attendanceLimit) isEligibleForUpgrade = true;
    }

    public double getPlanPrice(String plan) {
        switch (plan) {
            case "basic": return 6500;
            case "standard": return 12500;
            case "deluxe": return 18500;
            default: return -1;
        }
    }

    public String upgradePlan(String newPlan) {
        if (!isEligibleForUpgrade) return "Not eligible for upgrade";
        double newPrice = getPlanPrice(newPlan);
        if (newPrice == -1) return "Invalid plan";
        if (newPlan.equals(plan)) return "Already on this plan";
        this.plan = newPlan;
        this.price = newPrice;
        return "Plan upgraded successfully";
    }

    public void revertRegularMember(String reason) {
        // Reset member to default values when reverted
        resetMember();  // Reset attendance, loyalty points, etc.
        this.isEligibleForUpgrade = false;
        this.plan = "basic";  // Reset plan to basic
        this.price = 6500;  // Reset the price to basic price
        this.removalReason = reason;  // Store the reason for removal
        this.referralSource = "";  // Optionally clear referral source
    }

    @Override
    public void display() {
        super.display();  // Call parent display method to show common member details
        System.out.println("Plan: " + plan + " Price: " + price);
        if (!removalReason.isEmpty()) {
            System.out.println("Removal Reason: " + removalReason);
        } else {
            System.out.println("Removal Reason: Not Reverted");
        }
        System.out.println("Referral Source: " + (referralSource.isEmpty() ? "None" : referralSource));
    }
}
