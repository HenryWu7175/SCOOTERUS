public class rental {
    int rentalID;
    int scooterID;
    int renterID;
    String startTime;
    String endTime;
    double totalCost;
    double distanceTraveled;

    public rental(int rentalID, int scooterID, int renterID, String startTime, String endTime, double totalCost) {
        this.rentalID = rentalID;
        this.scooterID = scooterID;
        this.renterID = renterID;
        this.startTime = startTime;
        this.endTime = endTime;
        this.totalCost = totalCost;
        this.distanceTraveled = 0.0; // default distance traveled
    }
    
}
