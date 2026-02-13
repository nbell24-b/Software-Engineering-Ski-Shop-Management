import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class RentalView {
    private JFrame frame;

    private JTextField RentalID, Price, DateRented, DateReturned;

    //need to fix
    private JTextField CustomerId, FirstName, LastName, Phone, SkiierLevel, age;
    private JTextField productIdField, color, size, width, description, ModelYear, Brand, model;

    private JList<Rental> RentalList;
    private DefaultListModel<Rental> rentalDefaultListModel;
    private JList<Customer> CustomerList;
    private DefaultListModel<Customer> CustomerDefaultListModel;
    private JList<Product> productList;
    private DefaultListModel<Product> productDefaultListModel;

    private JPanel inputPanel, buttonPanel, topButtonsPanel, northPanel;
    private JButton NewRentalButton, LoadAllButton, CustomerPageButton, ProductPageButton, updateRentalButton;


    public RentalView() {
        frame = new JFrame();
        inputPanel = new JPanel();
        buttonPanel = new JPanel();
        topButtonsPanel = new JPanel();
        northPanel = new JPanel();

//rental

        RentalID = new JTextField(15);
        Price = new JTextField(5);
        DateRented = new JTextField(5);
        DateReturned = new JTextField(5);


        NewRentalButton = new JButton("Add a rental");
        LoadAllButton = new JButton("Load All pages");
        CustomerPageButton = new JButton("Customer Page");
        ProductPageButton = new JButton("Product Page");
        updateRentalButton = new JButton("update rental");


        rentalDefaultListModel = new DefaultListModel<>();
        RentalList = new JList<>(rentalDefaultListModel);
        RentalList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        productDefaultListModel = new DefaultListModel<>();
        productList = new JList<>(productDefaultListModel);
        productList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        CustomerDefaultListModel = new DefaultListModel<>();
        CustomerList = new JList<>(CustomerDefaultListModel);
        CustomerList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);


    }

    public void initializeRentalUI() {
        inputPanel.setLayout(new GridLayout(2, 5, 10, 10));
        inputPanel.add(new JLabel("rental ID:"));
        inputPanel.add(new JLabel("price:"));
        inputPanel.add(new JLabel("date rented:"));
        inputPanel.add(new JLabel("date returned:"));
        inputPanel.add(new JLabel(""));
        //inputPanel.add(new JLabel("customer id:"));

        inputPanel.add(RentalID);

        inputPanel.add(Price);
        inputPanel.add(DateRented);
        inputPanel.add(DateReturned);

        inputPanel.add(NewRentalButton);
        buttonPanel.add(LoadAllButton);
        buttonPanel.add(CustomerPageButton);
        //buttonPanel.add(ProductPageButton);
        buttonPanel.add(updateRentalButton);


        topButtonsPanel.add(ProductPageButton);
        topButtonsPanel.add(CustomerPageButton);

        northPanel.setLayout(new BorderLayout());

        northPanel.add(topButtonsPanel, BorderLayout.NORTH);
        northPanel.add(inputPanel, BorderLayout.CENTER);

        //frame.setLayout(new BorderLayout(10, 10));
        frame.add(northPanel, BorderLayout.NORTH);

        //northPanel.setLayout(new BorderLayout());
        //northPanel.add(topButtonsPanel, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel(new GridLayout(1, 3, 10, 10));

        JPanel rentalPanel = new JPanel(new BorderLayout());
        rentalPanel.add(new JLabel("Rentals"), BorderLayout.NORTH);
        rentalPanel.add(new JScrollPane(RentalList), BorderLayout.CENTER);

        JPanel customerPanel = new JPanel(new BorderLayout());
        customerPanel.add(new JLabel("Customers"), BorderLayout.NORTH);
        customerPanel.add(new JScrollPane(CustomerList), BorderLayout.CENTER);

        JPanel productPanel = new JPanel(new BorderLayout());
        productPanel.add(new JLabel("Products"), BorderLayout.NORTH);
        productPanel.add(new JScrollPane(productList), BorderLayout.CENTER);

        centerPanel.add(rentalPanel);
        centerPanel.add(customerPanel);
        centerPanel.add(productPanel);


        frame.setLayout(new BorderLayout(10, 10));
        frame.add(northPanel, BorderLayout.NORTH);
        frame.add(centerPanel, BorderLayout.CENTER);
        frame.add(buttonPanel, BorderLayout.SOUTH);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1100 , 400);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    public JList<Rental> getRentalList() {return RentalList;}
    public JTextField getRentalIdField() {return RentalID;}
    public JTextField getPriceField() {return Price;}
    public JTextField getDateRentedField() {return DateRented;}
    public JTextField getDateReturnedField() {return DateReturned;}

    public DefaultListModel<Rental> getRentalListModel() {return rentalDefaultListModel;}
    public JList<Customer> getCustomerList() {return CustomerList;}
    public JTextField getCustomerIdField() {return CustomerId;}
    public JTextField getFirstNameField() {return FirstName;}
    public JTextField getLastNameField() {return LastName;}
    public JTextField getPhoneField() {return Phone;}
    public JTextField getSkierLevelField() {return SkiierLevel;}
    public JTextField getAgeField() {return age;}

    public DefaultListModel<Customer> getCustomerListModel() {return CustomerDefaultListModel;}
    public JList<Product> getProductList() {return productList;}
    public JTextField getProductIdField() {return productIdField;}
    public JTextField getColorField() {return color;}
    public JTextField getSizeField() {return size;}
    public JTextField getWidthField() {return width;}
    public JTextField getDescriptionField() {return description;}
    public JTextField getModelYearField() {return ModelYear;}
    public JTextField getBrandField() {return Brand;}
    public JTextField getModelField() {return model;}
    public DefaultListModel<Product> getProductListModel() {return productDefaultListModel;}

    public void addActionListenerButtonNewRentalButton(ActionListener listener) {NewRentalButton.addActionListener(listener);}
    public void addActionListenerButtonAllButton(ActionListener listener) {LoadAllButton.addActionListener(listener);}
    public void addCustomerPageButtonListener(ActionListener listener) {CustomerPageButton.addActionListener(listener);}
    public void addProductPageButtonListener(ActionListener listener) {ProductPageButton.addActionListener(listener);}
    public void addUpdateRentalListener(ActionListener listener) {updateRentalButton.addActionListener(listener);}

    public void setVisible(boolean visible) {
        frame.setVisible(visible);
    }
}






