/*
Add a feature that recommends a ski size for the currently selected customer.
A new button labeled Recommend Ski must appear on the Customer page.
When the user clicks this button, a popup window must appear as a "What if" in which they can select different levels to get ski recommendations.
When adjusted there should be a popup showing a short message with the recommended ski size.
The recommendation can be based on very simple logic that only uses the customer age and skier level.
The logic does not need to be realistic. For example, the system can recommend size 150 for younger customers and size 170 for older customers.
The logic will be worked out by the client at a later time
If no customer is selected when the button is pressed, the popup should still appear and show a default message.
 */
import javax.swing.*;
import java.awt.event.*;
import java.util.*;

public class SkiRecommendation {

    private JFrame frame;//renamed from f
    private JList<Customer> customerList; //renamed from custList
    private DefaultListModel<Customer> customerModel; //renamed from custModel
    private JButton recommendationButton; //renamed from rectbtn
    private JSlider levelSlider;

    //removed fake customer
    // This should be with the database but I was lazy and didn't want to figure it out
    //ArrayList<String> fakeCusts;

    //broke this into its own constuctor and this will act as our view class
    public SkiRecommendation() {
        frame = new JFrame("Bad Ski Rec Slider");
        frame.setSize(500, 400);
        frame.setLayout(null);

        customerModel = new DefaultListModel<>();
        customerList = new JList<>(customerModel);
        customerList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
    }

//consistant with the way the rest of our UI is set up
        public void initializeSkiRecommendationUI() {
        //removed and put into a controller class for sinlge responsibility purpposes and also clarity
        //Again should be with the database
       /* customerModel = new DefaultListModel<>();
        for (String s : customerModel) {
            String name = s.split(":")[0];
            customerModel.addElement(name);
        }
        */
            //got rid of fake customer and everything with that



        JScrollPane sp = new JScrollPane(customerList);
        sp.setBounds(10, 10, 150, 300);
        frame.add(sp);

        recommendationButton = new JButton("Recommend Ski");
        recommendationButton.setBounds(180, 10, 150, 30);
        frame.add(recommendationButton);

        JLabel sliderLabel = new JLabel("Choose Ski Level:");
        sliderLabel.setBounds(180, 60, 150, 20);
        frame.add(sliderLabel);

        //I dont know what your levels are so I made my own up ...
        levelSlider = new JSlider(0, 2, 1); // 0=Beginner,1=Intermediate,2=Advanced
        levelSlider.setBounds(180, 85, 200, 50);
        levelSlider.setMajorTickSpacing(1);
        levelSlider.setPaintTicks(true);
        levelSlider.setPaintLabels(true);

        Hashtable<Integer, JLabel> labelTable = new Hashtable<>();
        labelTable.put(0, new JLabel("Beginner"));
        labelTable.put(1, new JLabel("Intermediate"));
        labelTable.put(2, new JLabel("Advanced"));
        levelSlider.setLabelTable(labelTable);

        frame.add(levelSlider);



        //dialog.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        //dialog.setVisible(true);
    }

//added getters so we can use them in controller
    public JFrame getFrame() {return frame;}
    public JList<Customer> getCustomerList() {return customerList;}
    public DefaultListModel<Customer> getCustomerModel() {return customerModel;}
    public JSlider getLevelSlider() {return levelSlider;}
//button logic outside of the view
    public void addRecommendationButtonListener(ActionListener listener) {recommendationButton.addActionListener(listener);}
    //page change
    public void setVisible(boolean visible) {
        frame.setVisible(visible);
    }
}
//}
