import java.sql.PreparedStatement;
import java.sql.SQLException;

public class
Rental {

    private int RentalID;
    private int Price;
    public String DateReturned;
    public String DateRented;
    private int CustomerID;

    public int getRentalID() { return RentalID; }
    public int getPrice() { return Price; }
    public String getDateReturned(){return DateReturned;}
    public String getDateRented(){return DateRented;};
    public int getCustomerID() { return CustomerID; }
    public void prepareInsertStatement(PreparedStatement preparedStatement) throws SQLException {
        preparedStatement.setInt(1, Price);
        preparedStatement.setString(2, DateRented);
        preparedStatement.setString(3, DateReturned);
        preparedStatement.setInt(4, CustomerID);
    }
    public Rental(int rentalID, int price, String dateRented, String dateReturned, int customerID) {
        this.RentalID = rentalID;
        this.CustomerID = customerID;
        this.Price = price;
        this.DateRented = dateRented;
        this.DateReturned = dateReturned;

    }
    public Rental(int price, String dateRented, String dateReturned, int customerID) {
        this.Price = price;
        this.DateRented = dateRented;
        this.DateReturned = dateReturned;
        this.CustomerID = customerID;
    }

    @Override
    public String toString() {

        return RentalID + " - $" + Price + "  Date Rented:" + DateRented + "  Date Returned:" + DateReturned + " Customer ID: " + CustomerID;
    }



}

