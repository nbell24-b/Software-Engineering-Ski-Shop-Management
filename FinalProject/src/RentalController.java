import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class RentalController {
    private RentalView view;
   //private Model model;
    private Customer currentSelectedCustomer;
    private Product currentSelectedProduct;
    private Rental currentSelectedRental;
    private CustomerView customerView;
    private ProductView productView;

    public RentalController(RentalView view, CustomerView customerView, ProductView productView) {
        this.view = view;
       // this.model = model;
        this.customerView = customerView;
        this.productView = productView;


        this.view.getRentalList().addListSelectionListener(new RentalListListener());
        this.view.addActionListenerButtonNewRentalButton(new NewRentalButtonListener());
        this.view.addActionListenerButtonAllButton(new AddLoadAllButtonListener());
        this.view.getCustomerList().addListSelectionListener(new RentalController.CustomerListListener());
        this.view.getProductList().addListSelectionListener(new ProductListListener());

        this.view.addUpdateRentalListener(new UpdateRentalListener());
        this.view.addCustomerPageButtonListener(new CustomerPageListener());
        this.view.addProductPageButtonListener(new ProductPageListener());
    }


//wasnt sure if could have use inheritance here
    //All listeners for each one of the 3 colums
    private class RentalListListener implements ListSelectionListener {
        @Override
        public void valueChanged(ListSelectionEvent e) {
            if (!e.getValueIsAdjusting()) {
                Rental selectedRental = view.getRentalList().getSelectedValue();
                currentSelectedRental = selectedRental;

                if (selectedRental != null) {

                    //view.getCustomerIdField().setText(String.valueOf(selectedCustomer.getCustomerID()));
                    view.getPriceField().setText(String.valueOf(selectedRental.getPrice()));
                    view.getDateRentedField().setText(selectedRental.getDateRented());
                    view.getDateReturnedField().setText(selectedRental.getDateReturned());

                }

            }
        }
    }
    private class CustomerListListener implements ListSelectionListener {
        @Override
        public void valueChanged(ListSelectionEvent e) {
            if (!e.getValueIsAdjusting()) {
                Customer selectedCustomer = view.getCustomerList().getSelectedValue();
                currentSelectedCustomer = selectedCustomer;
                if (selectedCustomer != null) {
                    view.getCustomerIdField().setText(String.valueOf(selectedCustomer.getCustomerID()));
                    view.getFirstNameField().setText(selectedCustomer.getFirstName());
                    view.getLastNameField().setText(String.valueOf(selectedCustomer.getLastName()));
                    view.getPhoneField().setText(String.valueOf(selectedCustomer.getPhone()));
                    view.getSkierLevelField().setText(selectedCustomer.getSkierLevel());
                    view.getAgeField().setText(String.valueOf(selectedCustomer.getAge()));
                }
            }
        }
    }
    private class ProductListListener implements ListSelectionListener {
        @Override
        public void valueChanged(ListSelectionEvent e) {
            if (!e.getValueIsAdjusting()) {
                Product selectedProduct = view.getProductList().getSelectedValue();
                currentSelectedProduct = selectedProduct;

                if (selectedProduct != null) {
                    view.getSizeField().setText(String.valueOf(selectedProduct.getSize()));
                    view.getWidthField().setText(String.valueOf(selectedProduct.getWidth()));
                    view.getDescriptionField().setText(selectedProduct.getDescription());
                    view.getBrandField().setText(selectedProduct.getBrand());
                    view.getModelField().setText(selectedProduct.getModel());
                }
                System.out.println(selectedProduct);
            }
        }
    }


//adds a new rental based on the selected customer and product as well as user input
    public class NewRentalButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            //int rentalID = Integer.parseInt(view.getRentalIdField().getText());
            int Price = Integer.parseInt(view.getPriceField().getText());
            String DateRented = view.getDateRentedField().getText();
            String DateReturned = view.getDateReturnedField().getText();
            int CustomerId = currentSelectedCustomer.getCustomerID();
            int productId = currentSelectedProduct.getProductID();


            Rental rental = new Rental(Price, DateRented, DateReturned, CustomerId);
           //inserts rental in our database and then model will also pick up that new pk rentalID
            //we return the primary key to rental id
            int RentalID = Model.insertRental(rental);
            //we then use that primary key when adding to our join table and adds based on that last Id
            //as well as our currently selected productID
            Model.insertProductRental(productId, RentalID);

            //clear txt
            view.getPriceField().setText("");
            view.getDateRentedField().setText("");
            view.getDateReturnedField().setText("");
        }

    }

    //updates rentals
    private class UpdateRentalListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            int rentalID = currentSelectedRental.getRentalID();
            int newPrice = Integer.parseInt(view.getPriceField().getText());
            String newDateRented = view.getDateRentedField().getText();
            String newDateReturned = view.getDateReturnedField().getText();
            Model.updateRental(rentalID, newPrice, newDateRented, newDateReturned);
            view.getRentalListModel().clear();

            for (Rental rental : Model.getRentalList()) {
                view.getRentalListModel().addElement(rental);
            }
            view.getPriceField().setText("");
            view.getDateRentedField().setText("");
            view.getDateReturnedField().setText("");
            System.out.println("Rental updated");
        }
    }


//loads all of our lists onto our rental page
    private class AddLoadAllButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            view.getCustomerListModel().clear();
            for (Customer customer : Model.getCustomerList()) {
                view.getCustomerListModel().addElement(customer);
            }

            view.getProductListModel().clear();
            //gets our product list
            for (Product product : Model.getProductList()) {
                boolean isAvailable = true;
                for (Rental rental : Model.getRentalList()) {
                    //gets rental list as well because we need to check if a product is being used
                    if (Model.productIsInRental(product.getProductID(), rental.getRentalID())) {
                        //in all of the products that have a rental, if the date retunred feild is empty or null
                        //then dont display it and gets set to false
                        //fix to store somewhere
                        if (rental.getDateReturned() == null || rental.getDateReturned().isEmpty()) {
                            isAvailable = false;
                            break;
                        }
                    }
                }
                //if it is avaible then we do display it becuasee the product is avaible and
                //not currently being rented
                if (isAvailable) {
                    view.getProductListModel().addElement(product);
                }
            }

            view.getRentalListModel().clear();
            for (Rental rental : Model.getRentalList()) {
                view.getRentalListModel().addElement(rental);
            }
        }
    }



    //switch pages
    private class CustomerPageListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            view.setVisible(false);
            customerView.setVisible(true);
        }
    }

    private class ProductPageListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            view.setVisible(false);
            productView.setVisible(true);
        }
    }

}




