import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Product {
    private int ProductID;
    private String Color;
    private int Size;
    private int Width;
    private String Description;
    private int ModelYear;
    private String Brand;
    private String Model;


    public Product(String color, int size, int width, String description, int modelYear, String brand, String model) {
        this.Color = color;
        this.Size = size;
        this.Width = width;
        this.Description = description;
        this.ModelYear = modelYear;
        this.Brand = brand;
        this.Model = model;
    }
    //need to get rid of so we dont use id
    public Product(int productID, String color, int size, int width, String description, int modelYear, String brand, String model) {
        this.ProductID = productID;
        this.Color = color;
        this.Size = size;
        this.Width = width;
        this.Description = description;
        this.ModelYear = modelYear;
        this.Brand = brand;
        this.Model = model;
    }


    public void prepareInsertStatement(PreparedStatement preparedStatement) throws SQLException {
        preparedStatement.setString(1, Color);
        preparedStatement.setInt(2, Size);
        preparedStatement.setInt(3, Width);
        preparedStatement.setString(4, Description);
        preparedStatement.setInt(5, ModelYear);
        preparedStatement.setString(6, Brand);
        preparedStatement.setString(7, Model);


    }
    public int getProductID() { return ProductID; }
    public String getColor() { return Color; }
    public int getSize() { return Size; }
    public int getWidth() { return Width; }
    public String getDescription() { return Description; }
    public int getModelYear() { return ModelYear; }
    public String getBrand() { return Brand; }
    public String getModel() { return Model; }

    @Override
    public String toString() {
        return ProductID + " - " + Brand + " " + Model + " (" + Color + ")" + "-" + Size + "cm";
    }
}

