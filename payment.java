public class payment {
    int paymentID;
    int rentalID;
    double totalCost;
    double amountPaidSoFar;

    public payment(int paymentID, int rentalID, double totalCost) {
        this.paymentID = paymentID;
        this.rentalID = rentalID;
        this.totalCost = totalCost;
    }
    

    private void processPayment(double totalCost) {
        // use stripe API to process payment
        double amountPaid = StripeAPI.processPayment(totalCost);
        amountPaidSoFar += amountPaid;
    }

    private void refundPayment( double amountPaidSoFar) {
        // use stripe API to refund payment
        StripeAPI.refundPayment(amountPaidSoFar);
        amountPaidSoFar = 0.0; // reset amount paid so far after refund
    }
    private void updateScooterAvailability(scooter rentedScooter) {
        rentedScooter.isAvailable = true;
    }
}
