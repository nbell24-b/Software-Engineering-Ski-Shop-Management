import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Customer {

    private int CustomerID;
    private String FirstName;
    private String LastName;
    private String Phone;
    private String SkierLevel;
    private int Age;




    public int getCustomerID() { return CustomerID; }
    public String getFirstName(){return FirstName; }
    public String getLastName() { return LastName; }
    public String getPhone() { return Phone; }
    public String getSkierLevel(){ return SkierLevel;}
    public int getAge(){ return Age;}

    public Customer(int CustomerID, String FirstName,String LastName, String Phone, String SkierLevel, int Age) {
        this.CustomerID = CustomerID;
        this.FirstName = FirstName;
        this.LastName = LastName;
        this.Phone = Phone;
        this.SkierLevel = SkierLevel;
        this.Age = Age;
    }

    public Customer(String FirstName, String LastName, String Phone, String SkierLevel, int Age) {
        this.FirstName = FirstName;
        this.LastName = LastName;
        this.Phone = Phone;
        this.SkierLevel = SkierLevel;
        this.Age = Age;
    }


    public void prepareInsertStatement(PreparedStatement preparedStatement) throws SQLException {
        preparedStatement.setString(1, FirstName);
        preparedStatement.setString(2, LastName);
        preparedStatement.setString(3, Phone);
        preparedStatement.setString(4, SkierLevel);
        preparedStatement.setInt(5, Age);




    }
    @Override
    public String toString() {
        return CustomerID + " - " + FirstName + " " + LastName + " " + Phone;
    }


}

