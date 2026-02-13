import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SkiRecommendationController {
    private SkiRecommendation view;
    //private Model model;
    //private JSlider getLevelSlider;


    public SkiRecommendationController(SkiRecommendation view) {
        this.view = view;
        //this.model = model;
       // this.getLevelSlider = getLevelSlider;

        view.addRecommendationButtonListener(new RecommendButtonListener());

        //this gets the customer info similary to the split stuff that they originally had with the name
        //tried to just get name at frist but we also need age so decided to pass in the entire object
        DefaultListModel<Customer> customerModel = view.getCustomerModel();
        customerModel.clear();
        for (Customer customer : Model.getCustomerList()) {
            customerModel.addElement(customer);
        }


    }
    //recommoned button listenier instead of logic all within one class
    private class RecommendButtonListener implements ActionListener{
        @Override
        public void actionPerformed(ActionEvent e) {
            JList<Customer> customerList = view.getCustomerList();
            try {
                //use our customer list now and selected value
                Customer selectedCustomer = view.getCustomerList().getSelectedValue();
                //currentSelectedCustomer = selectedCustomer;
                //similar verification
                if (selectedCustomer == null) {
                    JOptionPane.showMessageDialog(view.getFrame(),
                            "No customer selected!\nDefault size recommendation: 160cm",
                            "Ski Recommendation",
                            JOptionPane.INFORMATION_MESSAGE);
                    return;
                }
                //get the values we need
                String nm = selectedCustomer.getFirstName();
                int ag = selectedCustomer.getAge();
                //got rid of split stuff

                int sliderVal = view.getLevelSlider().getValue();

                String sliderLvl = "Unknown";
                if (sliderVal == 0) sliderLvl = "Beginner";
                else if (sliderVal == 1) sliderLvl = "Intermediate";
                else if (sliderVal == 2) sliderLvl = "Advanced";

                int baseSize = 160;
                if (ag < 30) baseSize = 150;
                else baseSize = 170;

                if (sliderVal == 0) baseSize -= 10;
                else if (sliderVal == 2) baseSize += 10;

                JOptionPane.showMessageDialog(view.getFrame(),
                        "Customer: " + nm + "\nAge: " + ag + "\nFake Level: " + sliderLvl + "\n" +
                                "Recommended ski size: " + baseSize + " cm\n" +
                                "TODO: Save this somewhere maybe?",
                        "Ski Recommendation",
                        JOptionPane.INFORMATION_MESSAGE);
            } catch (Exception ex) {

            }
        }
    }

}

