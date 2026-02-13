import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ProductController {
    private ProductView view;
    private Model model;
    private Product currentSelectedProduct;
    private CustomerView customerView;
    private RentalView rentalView;


    public ProductController(ProductView view, CustomerView customerView, RentalView rentalView) {
        this.view = view;
       // this.model = model;
        this.customerView = customerView;
        this.rentalView = rentalView;

        this.view.getProductList().addListSelectionListener(new ProductListListener());

        this.view.addActionListenerButtonAddButton(new AddProductButtonListener());
        this.view.addActionListenerButtonLoadButton(new AddLoadButtonListener());
        this.view.addActionListenerCustomerPageButton(new CustomerPageListener());
        this.view.addActionListenerRentalPageButton(new RentalPageListener());
        this.view.addActionListenerSearchButton(new SearchButtonListener());
        this.view.addMostUsedProductButtonListener(new MostUsedProductButtonListener());


    }

    private class ProductListListener implements ListSelectionListener {
        @Override
        public void valueChanged(ListSelectionEvent e) {
            if (!e.getValueIsAdjusting()) {
                Product selectedProduct = view.getProductList().getSelectedValue();
                currentSelectedProduct = selectedProduct;

                if (selectedProduct != null) {
                    view.getProductIdField().setText(String.valueOf(selectedProduct.getProductID()));
                    view.getColorField().setText(selectedProduct.getColor());
                    view.getSizeField().setText(String.valueOf(selectedProduct.getSize()));
                    view.getWidthField().setText(String.valueOf(selectedProduct.getWidth()));
                    view.getDescriptionField().setText(selectedProduct.getDescription());
                    view.getModelYearField().setText(String.valueOf(selectedProduct.getModelYear()));
                    view.getBrandField().setText(selectedProduct.getBrand());
                    view.getModelField().setText(selectedProduct.getModel());
                }

                System.out.println(selectedProduct);
            }
        }
    }
    public class AddProductButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {

            String color = view.getColorField().getText();
            int size = Integer.parseInt(view.getSizeField().getText());
            int width = Integer.parseInt(view.getWidthField().getText());
            String description = view.getDescriptionField().getText();
            int modelYear = Integer.parseInt(view.getModelYearField().getText());
            String brand = view.getBrandField().getText();
            String modelName = view.getModelField().getText();

            Product product = new Product(color, size, width, description, modelYear, brand, modelName);
            Model.insertProduct(product);

            view.getProductIdField().setText("");
            view.getColorField().setText("");
            view.getSizeField().setText("");
            view.getWidthField().setText("");
            view.getDescriptionField().setText("");
            view.getModelYearField().setText("");
            view.getBrandField().setText("");
            view.getModelField().setText("");
        }
    }


    private class AddLoadButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            view.getProductListModel().clear();
            for (Product product : Model.getProductList()) {
                view.getProductListModel().addElement(product);
            }
        }
    }

    private class SearchButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            view.getSummaryListModel().clear();
            String searchByName = view.getSearchField().getText();
            for (Product product : Model.getProductList()) {
                //compares to similar strings in the toString
                if (product.toString().contains(searchByName)) {
                    view.getSummaryListModel().addElement(product);
                }
            }
        }
    }

    //gets the most rented producst
    private class MostUsedProductButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            view.getSummaryListModel().clear();

            for (Product product : Model.getProductList()) {
                //gets the value retunred from function in model
                int count = Model.getTotalTimesRented(product.getProductID());{
                    //if that value is greater than 2 then display as a "popular ski"
                    if (count > 2) { //increase count with more products and rentals
                        view.getSummaryListModel().addElement(product);
                    }
                }
            }
        }
    }


//Swap pages
    private class CustomerPageListener implements ActionListener {
            @Override
            public void actionPerformed(ActionEvent e) {
                view.setVisible(false);
                customerView.setVisible(true);
            }
        }

        private class RentalPageListener implements ActionListener {
            @Override
            public void actionPerformed(ActionEvent e) {
                view.setVisible(false);
                rentalView.setVisible(true);
            }
        }


    }
