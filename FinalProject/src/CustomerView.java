import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class CustomerView {
    private JFrame frame;
    private JTextField CustomerId,FirstName,LastName,Phone,SkiierLevel,age, searchField;

    private JList<Customer> CustomerList;
    private DefaultListModel<Customer> CustomerDefaultListModel;

    private DefaultListModel<Customer> summaryDefaultListModel;
    private JList<Customer> summaryList;

    private JPanel inputPanel, buttonPanel, topButtonsPanel, northPanel, searchPanel;

    private JButton addCustomerButton, loadCustomerButton, ProductPageButton, RentalPageButton, RecommendSkiButton, searchButton, currentlyRentedButton ;



    public CustomerView() {
        frame = new JFrame();
        inputPanel = new JPanel();
        buttonPanel = new JPanel();
        topButtonsPanel = new JPanel();
        northPanel = new JPanel();
        searchPanel = new JPanel();



        CustomerId = new JTextField(15);
        FirstName = new JTextField(15);
        LastName = new JTextField(5);
        Phone = new JTextField(5);
        SkiierLevel = new JTextField(5);
        age = new JTextField(5);
        searchField = new JTextField(20);



        loadCustomerButton = new JButton("load all Customer");
        addCustomerButton = new JButton("Add Customer");
        ProductPageButton = new JButton("Product Page");
        RentalPageButton = new JButton("Rental Page");
        RecommendSkiButton = new JButton("recommend Ski");
        searchButton = new JButton("Search");
        currentlyRentedButton = new JButton("Customer Currently Renting Products");



        CustomerDefaultListModel = new DefaultListModel<>();
        CustomerList = new JList<>(CustomerDefaultListModel);
        CustomerList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        summaryDefaultListModel = new DefaultListModel<>();
        summaryList = new JList<>(summaryDefaultListModel);
        summaryList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);


    }
    public void initializeCustomerUI() {
        inputPanel.setLayout(new GridLayout(2, 5, 10, 10));
        inputPanel.add(new JLabel("Customer ID:"));
        inputPanel.add(new JLabel("First Name:"));
        inputPanel.add(new JLabel("Last Name:"));
        inputPanel.add(new JLabel("Phone:"));
        inputPanel.add(new JLabel("Skier Level:"));
        inputPanel.add(new JLabel("Age:"));
        inputPanel.add(new JLabel(""));

        inputPanel.add(CustomerId);
        inputPanel.add(FirstName);
        inputPanel.add(LastName);
        inputPanel.add(Phone);
        inputPanel.add(SkiierLevel);
        inputPanel.add(age);
        inputPanel.add(addCustomerButton);


        buttonPanel.setLayout(new BorderLayout());
        buttonPanel.add(loadCustomerButton, BorderLayout.WEST);
        buttonPanel.add(currentlyRentedButton, BorderLayout.EAST);

        //nav bar
        topButtonsPanel.add(ProductPageButton);
        topButtonsPanel.add(RentalPageButton);
        topButtonsPanel.add(RecommendSkiButton);

        northPanel.setLayout(new BorderLayout());
        northPanel.add(topButtonsPanel, BorderLayout.NORTH);
        northPanel.add(inputPanel, BorderLayout.CENTER);


        frame.setLayout(new BorderLayout(10, 10));
        frame.add(northPanel, BorderLayout.NORTH);

        JScrollPane customerScroll = new JScrollPane(CustomerList);
        customerScroll.setPreferredSize(new Dimension(350, 0));
        frame.add(customerScroll, BorderLayout.WEST);

        JScrollPane summeryScroll = new JScrollPane(summaryList);
        summeryScroll.setPreferredSize(new Dimension(350, 0));
        frame.add(summeryScroll, BorderLayout.EAST);

        searchPanel.add(searchField);
        searchPanel.add(searchButton);

        frame.add(searchPanel, BorderLayout.CENTER);
        frame.add(buttonPanel, BorderLayout.SOUTH);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1100, 400);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

    }
    public JList<Customer> getCustomerList() {return CustomerList;}
    public JTextField getCustomerIdField() {return CustomerId;}
    public JTextField getFirstNameField() {return FirstName;}
    public JTextField getLastNameField() {return LastName;}
    public JTextField getPhoneField() {return Phone;}
    public JTextField getSkierLevelField() {return SkiierLevel;}
    public JTextField getAgeField() {return age;}
    public DefaultListModel<Customer> getCustomerListModel() {return CustomerDefaultListModel;}

    public void addActionListenerButtonAddCustomerButton(ActionListener listener){addCustomerButton.addActionListener(listener);}
    public void addActionListenerButtonLoadCustomerButton(ActionListener listener){loadCustomerButton.addActionListener(listener);}
    public void addGoToProductListener(ActionListener listener) {ProductPageButton.addActionListener(listener);}
    public void addGoToRentalListener(ActionListener listener) {RentalPageButton.addActionListener(listener);}
    public void addRecommendSkiListener(ActionListener listener) {RecommendSkiButton.addActionListener(listener);}
    public void addCurrentlyRentedButtonListener(ActionListener listener) {currentlyRentedButton.addActionListener(listener);}


    public JTextField getSearchField() { return searchField; }
    public DefaultListModel<Customer> getSummaryListModel() { return summaryDefaultListModel; }
    public void addActionListenerSearchButton(ActionListener listener){ searchButton.addActionListener(listener); }

    public void setVisible(boolean visible) {
        frame.setVisible(visible);
    }
}
