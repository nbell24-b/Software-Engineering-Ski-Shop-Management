import java.sql.*;
import java.util.ArrayList;

public class Model {
    private static Connection connection;

    public Model() {
        try {
            this.connection = DatabaseConnection.getConnection();
            System.out.println("Connected to the database");
            //create table if not exist
            createTableIfNotExists();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static void createTableIfNotExists() {
        String cmdCustomer = """
                CREATE TABLE IF NOT EXISTS Customer (
                Customer_ID INTEGER PRIMARY KEY AUTOINCREMENT,
                First_Name TEXT NOT NULL,
                Last_Name TEXT NOT NULL,
                Age INTEGER NOT NULL,
                Phone TEXT NOT NULL,
                Skier_Level TEXT NOT NULL
                )
                
                """;
        String cmdRental = """
                CREATE TABLE IF NOT EXISTS Rental (
                Rental_ID INTEGER PRIMARY KEY AUTOINCREMENT,
                Price INTEGER NOT NULL,
                Date_Rented TEXT,
                Date_Returned TEXT NOT NULL,
                Customer_ID INTEGER NOT NULL,
                FOREIGN KEY (Customer_ID) REFERENCES Customer(Customer_ID)
                )
                """;
        String cmdProductRental = """
                CREATE TABLE IF NOT EXISTS Product_Rental (
                Product_ID INTEGER NOT NULL,
                Rental_ID INTEGER NOT NULL,
                PRIMARY KEY (Product_ID, Rental_ID),
                FOREIGN KEY (Product_ID) REFERENCES Product(Product_ID),
                FOREIGN KEY (Rental_ID) REFERENCES Rental(Rental_ID)
                )
                """;
        String cmdProduct = """
                CREATE TABLE IF NOT EXISTS Product(
                Product_ID INTEGER PRIMARY KEY AUTOINCREMENT,
                Color TEXT NOT NULL,
                Size INTEGER NOT NULL,
                Width INTEGER NOT NULL,
                Description TEXT NOT NULL,
                Model_Year INTEGER NOT NULL,
                Brand TEXT NOT NULL,
                Model TEXT NOT NULL
                )
                """;
        try (Statement statement = connection.createStatement()) {
            statement.execute(cmdCustomer);
            statement.execute(cmdRental);
            statement.execute(cmdProductRental);
            statement.execute(cmdProduct);
            System.out.println("Tables created or already exists");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    //Product
    public static void insertProduct(Product product) {

        String cmdInsert = "INSERT INTO Product (Color, Size, Width, Description, Model_Year, Brand, Model  ) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (PreparedStatement preparedStatement = connection.prepareStatement(cmdInsert)) {
            product.prepareInsertStatement(preparedStatement);
            preparedStatement.executeUpdate();
            System.out.println("Product inserted successfully");

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    public static ArrayList<Product> getProductList() {
        ArrayList<Product> products = new ArrayList<>();

        String cmdSelect = "SELECT Product_ID, Color, Size, Width, Description, Model_Year, Brand, Model  FROM Product";

        try (Statement statement = connection.createStatement();
             ResultSet rs = statement.executeQuery(cmdSelect)) {

            while (rs.next()) {
                int id = rs.getInt("Product_ID");
                String Color = rs.getString("Color");
                int Size = rs.getInt("Size");
                int Width = rs.getInt("Width");
                String Description = rs.getString("Description");
                int ModelYear = rs.getInt("Model_Year");
                String Brand = rs.getString("Brand");
                String ModelName = rs.getString("Model");

                Product product = new Product(id, Color, Size, Width, Description, ModelYear, Brand, ModelName);

                products.add(product);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return products;
    }



//Customer
    public static ArrayList<Customer> getCustomerList() {
        ArrayList<Customer> customers = new ArrayList<>();

        String cmdSelectCustomers = "SELECT Customer_ID, First_Name, Last_Name, Phone, Skier_Level, Age  FROM Customer";

        try (Statement statement = connection.createStatement();
             ResultSet rs = statement.executeQuery(cmdSelectCustomers)) {

            while (rs.next()) {
                int Id = rs.getInt("Customer_ID");
                String FirstName = rs.getString("First_Name");
                String Last_Name = rs.getString("Last_Name");
                String Phone = rs.getString("Phone");
                String SkierLevel = rs.getString("Skier_Level");
                int Age = rs.getInt("Age");

                Customer customer = new Customer(Id, FirstName, Last_Name, Phone, SkierLevel, Age);

                customers.add(customer);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return customers;
    }


    public static void insertCustomer(Customer customer) {

        String cmdInsertCustomer = "INSERT INTO Customer (First_Name, Last_Name, Phone, Skier_Level, Age) VALUES (?, ?, ?, ?, ?)";

        try (PreparedStatement preparedStatement = connection.prepareStatement(cmdInsertCustomer)) {
            customer.prepareInsertStatement(preparedStatement);
            preparedStatement.executeUpdate();
            System.out.println("customer inserted");

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }




//Rental
    public static ArrayList<Rental> getRentalList() {
        ArrayList<Rental> rentals = new ArrayList<>();

        String cmdSelectRental = "SELECT Rental_ID, Price, Date_Rented, Date_returned, Customer_ID FROM Rental";

        try (Statement statement = connection.createStatement();
             ResultSet rs = statement.executeQuery(cmdSelectRental)) {

            while (rs.next()) {
                int RentalID = rs.getInt("Rental_ID");
                int Price = rs.getInt("Price");
                String DateRented = rs.getString("Date_Rented");
                String DateReturned = rs.getString("Date_returned");
                int CustomerID = rs.getInt("Customer_ID");

                Rental rental = new Rental(RentalID, Price, DateRented, DateReturned, CustomerID);
                rentals.add(rental);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return rentals;
    }

    //returns the id of the last row inserted to use in the controller
    public static int insertRental(Rental rental) {
        String cmdInsertRental = "INSERT INTO Rental (Price, Date_Rented, Date_returned, Customer_ID) VALUES (?, ?, ?, ?)";

        try (PreparedStatement preparedStatement = connection.prepareStatement(cmdInsertRental)) {
            rental.prepareInsertStatement(preparedStatement);
            preparedStatement.executeUpdate();
            System.out.println("rental inserted");

            try (Statement stmt = connection.createStatement();
                 //its added, so then we have a sql function that takes the last insert of the PK rental id
                 //returns the last id so we can use in controller to create our connection between join tabels
                 ResultSet rs = stmt.executeQuery("SELECT last_insert_rowid() AS id")) {
                if (rs.next()) {
                    return rs.getInt("id");
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return 0;
    }


//function to add into our join table
    public static void insertProductRental(int productId, int rentalId) {
        String cmdJoinInsert = "INSERT INTO Product_Rental (Product_ID, Rental_ID) VALUES (?, ?)";

        try (PreparedStatement ps = connection.prepareStatement(cmdJoinInsert)) {
            ps.setInt(1, productId);
            ps.setInt(2, rentalId);
            ps.executeUpdate();
            System.out.println("product_rental inserted");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    //total times rented
    public static int getTotalTimesRented(int productId) {
        //gets all of the times product id has a rental id in productRental
        String totalTimesRentedCmd = "SELECT COUNT(*) AS count FROM Product_Rental WHERE Product_ID = ?";
        try (PreparedStatement ps = connection.prepareStatement(totalTimesRentedCmd)) {
            ps.setInt(1, productId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt("COUNT");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return 0;
    }



//All this does is selects all of the products that have a rental
    public static boolean productIsInRental(int productId, int rentalId) {
        String cmdProductsWithRentals = "SELECT * FROM Product_Rental WHERE Product_ID = ? AND Rental_ID = ?";
        try (PreparedStatement ps = connection.prepareStatement(cmdProductsWithRentals)) {
            ps.setInt(1, productId);
            ps.setInt(2, rentalId);
            ResultSet rs = ps.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static void updateRental(int rentalID, int price, String dateRented, String dateReturned) {
        String cmdUpdateRental = "UPDATE Rental SET Price = ?, Date_Rented = ?, Date_Returned = ? WHERE Rental_ID = ? ";
        try (PreparedStatement ps = connection.prepareStatement(cmdUpdateRental)) {
            ps.setInt(1, price);
            ps.setString(2, dateRented);
            ps.setString(3, dateReturned);
            ps.setInt(4, rentalID);
            ps.executeUpdate();
            System.out.println("Rental updated successfully");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }



}