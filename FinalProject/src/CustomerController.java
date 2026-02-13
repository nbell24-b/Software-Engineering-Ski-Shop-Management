import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CustomerController {
    private CustomerView view;
    //private Model model;
    private Customer currentSelectedCustomer;
    private ProductView productView;
    private RentalView rentalView;
    private SkiRecommendation skiRecommendation;

    public CustomerController(CustomerView view, ProductView productView, RentalView rentalView, SkiRecommendation skiRecommendation) {
        this.view = view;
        //this.model = model;
        this.productView = productView;
        this.rentalView = rentalView;
        this.skiRecommendation = skiRecommendation;

        this.view.getCustomerList().addListSelectionListener(new CustomerListListener());
        this.view.addActionListenerButtonAddCustomerButton(new AddCustomerButtonListener());
        this.view.addActionListenerButtonLoadCustomerButton(new AddLoadCustomerButtonListener());
        this.view.addActionListenerSearchButton(new SearchButtonListener());
        this.view.addCurrentlyRentedButtonListener(new currentlyRentedButtonListener());

        this.view.addRecommendSkiListener(new RecommendSkiListener());
        this.view.addGoToProductListener(new ProductPageListener());
        this.view.addGoToRentalListener(new RentalPageListener());
    }

    public class CustomerListListener implements ListSelectionListener {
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
    public class AddCustomerButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            //int CustomerID = Integer.parseInt((view.getCustomerIdField().getText()));
            String FirstName = view.getFirstNameField().getText();
            String LastName = view.getLastNameField().getText();
            String Phone = view.getPhoneField().getText();
            String SkierLevel = view.getSkierLevelField().getText();
            int Age = Integer.parseInt(view.getAgeField().getText());

            Customer customer = new Customer(FirstName, LastName, Phone, SkierLevel, Age);
            Model.insertCustomer(customer);

            view.getCustomerIdField().setText("");
            view.getFirstNameField().setText("");
            view.getLastNameField().setText("");
            view.getPhoneField().setText("");
            view.getSkierLevelField().setText("");
            view.getAgeField().setText("");

        }
    }
    //loads all customers
    private class AddLoadCustomerButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            view.getCustomerListModel().clear();
            for (Customer customer : Model.getCustomerList()) {
                view.getCustomerListModel().addElement(customer);
            }
        }
    }
    //search button, gets by similar names and will get all similar names
    private class SearchButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            view.getSummaryListModel().clear();
            String searchByName = view.getSearchField().getText();
            for (Customer customer : Model.getCustomerList()) {
                //compares to similar strings
                if (customer.toString().contains(searchByName)) {
                    //adds to our summery list on the right
                    view.getSummaryListModel().addElement(customer);
                }
            }
        }
    }
    //button that gets all of the currently rented skis - fulfills summary requriemnets
    private class currentlyRentedButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            view.getSummaryListModel().clear();
            for (Customer customer : Model.getCustomerList()) {
                for (Rental rental : Model.getRentalList()) {
                    //compare both rental id and customer id, checks if a rental belongs to a customer
                    if (rental.getCustomerID() == customer.getCustomerID()) {
                        //compares date again so we can see what is being currently rented
                        if (rental.getDateReturned() == null || rental.getDateReturned().isEmpty())
                            view.getSummaryListModel().addElement(customer);
                    }
                }
            }
        }
    }


    //page changes
    private class ProductPageListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            view.setVisible(false);
            productView.setVisible(true);
        }
    }

    private class RentalPageListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            view.setVisible(false);
            rentalView.setVisible(true);
        }
    }

        private class RecommendSkiListener implements ActionListener {
            @Override
            public void actionPerformed(ActionEvent e) {
                skiRecommendation.getFrame().setVisible(true);
            }
        }


    }



