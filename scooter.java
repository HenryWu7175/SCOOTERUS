public class scooter {
    int scooterID;
    int ownerID;
    String model;
    String[] location = new String[2]; //latitude and longitude
    public boolean isAvailable;
    double pricePerHour;
    private double speedLimit;


    public scooter(int scooterID, String model, String location, boolean isAvailable, double pricePerHour) {
        this.scooterID = scooterID;
        this.model = model;
        this.location[0] = location.split(",")[0]; //latitude
        this.location[1] = location.split(",")[1]; //longitude
        this.isAvailable = isAvailable;
        this.pricePerHour = pricePerHour;
        this.speedLimit = 25.0; // default speed limit in km/h
    }
    
    public String[] getLocation() {
        //google maps api to get location from latitude and longitude
        return location;
    }

}
