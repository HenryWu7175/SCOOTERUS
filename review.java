public class review {
    int reviewID;
    int rentalID;
    int renterID;
    double rating;
    String comment;

    public review(int reviewID, int rentalID, int renterID, double rating, String comment) {
        this.reviewID = reviewID;
        this.rentalID = rentalID;
        this.renterID = renterID;
        this.rating = rating;
        this.comment = comment;
    }

}
