import javax.swing.*;

public class Main {
    public static void main(String[] args) {
            Model model = new Model();
//main look gross becuase I decided to use so many views and controllers
        SkiRecommendation skiRecommendation = new SkiRecommendation();
        skiRecommendation.initializeSkiRecommendationUI();
        skiRecommendation.setVisible(false);

        RentalView rentalView = new RentalView();
        rentalView.initializeRentalUI();
        rentalView.setVisible(false);

        CustomerView customerView = new CustomerView();
        customerView.initializeCustomerUI();
        customerView.setVisible(false);

        ProductView productView = new ProductView();
        productView.initializeProductUI();
        productView.setVisible(true);

    CustomerController customerController = new CustomerController(customerView, productView, rentalView,skiRecommendation);
    ProductController productController = new ProductController(productView, customerView, rentalView);
    RentalController rentalController = new RentalController(rentalView, customerView, productView);
    SkiRecommendationController skiController = new SkiRecommendationController(skiRecommendation);



    }
}




