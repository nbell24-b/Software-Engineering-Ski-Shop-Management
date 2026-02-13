import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class ProductView {
    private JFrame frame;
    private JTextField productIdField,color,size,width,description,ModelYear,Brand,model,searchField ;
    private JButton addProductButton, loadButton, CustomerPageButton, RentalPageButton, searchButton,mostUsedProductButton;

    private JList<Product> productList;
    private DefaultListModel<Product> productDefaultListModel;

    private DefaultListModel<Product> summaryDefaultListModel;
    private JList<Product> summaryList;

    private JPanel inputPanel, buttonPanel,topButtonsPanel, northPanel, searchPanel;




    public ProductView() {
        frame = new JFrame();
        inputPanel = new JPanel();
        buttonPanel = new JPanel();
        topButtonsPanel = new JPanel();
        northPanel = new JPanel();
        searchPanel = new JPanel();

        searchField = new JTextField(20);
        productIdField = new JTextField(15);
        color = new JTextField(15);
        size = new JTextField(5);
        width = new JTextField(5);
        description = new JTextField(5);
        ModelYear = new JTextField(5);
        Brand = new JTextField(5);
        model = new JTextField(5);


        loadButton = new JButton("load all products");
        addProductButton = new JButton("Add Products");
        CustomerPageButton = new JButton("Customer Page");
        RentalPageButton = new JButton("Rental Page");
        searchButton = new JButton("Search");
        mostUsedProductButton = new JButton("most used products");


        productDefaultListModel = new DefaultListModel<>();
        productList = new JList<>(productDefaultListModel);
        productList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        summaryDefaultListModel = new DefaultListModel<>();
        summaryList = new JList<>(summaryDefaultListModel);
        summaryList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

    }
    public void initializeProductUI() {
        inputPanel.setLayout(new GridLayout(2, 5, 10, 10));
        inputPanel.add(new JLabel("ID:"));
        inputPanel.add(new JLabel("Color:"));
        inputPanel.add(new JLabel("Size:"));
        inputPanel.add(new JLabel("Width:"));
        inputPanel.add(new JLabel("Description:"));
        inputPanel.add(new JLabel("Year of Model:"));
        inputPanel.add(new JLabel("Brand:"));
        inputPanel.add(new JLabel("Model of ski:"));
        inputPanel.add(new JLabel(""));

        inputPanel.add(productIdField);
        inputPanel.add(color);
        inputPanel.add(size);
        inputPanel.add(width);
        inputPanel.add(description);
        inputPanel.add(ModelYear);
        inputPanel.add(Brand);
        inputPanel.add(model);
        inputPanel.add(addProductButton);

        buttonPanel.setLayout(new BorderLayout());
        buttonPanel.add(loadButton, BorderLayout.WEST);
        buttonPanel.add(mostUsedProductButton, BorderLayout.EAST);


        topButtonsPanel.add(CustomerPageButton);
        topButtonsPanel.add(RentalPageButton);

        northPanel.setLayout(new BorderLayout());
        northPanel.add(topButtonsPanel, BorderLayout.NORTH);
        northPanel.add(inputPanel, BorderLayout.CENTER);



        frame.setLayout(new BorderLayout(10, 10));
        frame.add(northPanel, BorderLayout.NORTH);


        JScrollPane productScroll = new JScrollPane(productList);
        productScroll.setPreferredSize(new Dimension(350, 0));
        frame.add(productScroll, BorderLayout.WEST);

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


    public void addActionListenerButtonAddButton(ActionListener listener){addProductButton.addActionListener(listener);}
    public void addActionListenerButtonLoadButton(ActionListener listener){loadButton.addActionListener(listener);}
    public void addActionListenerCustomerPageButton(ActionListener listener){CustomerPageButton.addActionListener(listener);}
    public void addActionListenerRentalPageButton(ActionListener listener){ RentalPageButton.addActionListener(listener);}
    public void addMostUsedProductButtonListener(ActionListener listener) {mostUsedProductButton.addActionListener(listener);}


    public JTextField getSearchField() { return searchField; }
    public DefaultListModel<Product> getSummaryListModel() { return summaryDefaultListModel; }
    public void addActionListenerSearchButton(ActionListener listener){ searchButton.addActionListener(listener); }


    public void setVisible(boolean visible) {
        frame.setVisible(visible);
    }

}
