import java.awt.*;
import java.time.LocalDate;
import javax.swing.*;

public class HarvestEstimate extends JFrame {
    private JComboBox<String> cropSelector;
    private JTextField areaField;

    public HarvestEstimate() {
        setTitle("AgriTrack - Crop Yield Estimator");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(4, 2, 10, 10));

        // UI Components
        add(new JLabel("Select Crop:"));
        String[] crops = {"Potato (Root)", "Carrot (Root)", "Wheat (Grain)", "Rice (Grain)"};
        cropSelector = new JComboBox<>(crops);
        add(cropSelector);

        add(new JLabel("Land Area (Hectares):"));
        areaField = new JTextField();
        add(areaField);

        JButton calculateBtn = new JButton("Calculate");
        add(calculateBtn);

        // Event Handling
        calculateBtn.addActionListener(e -> performCalculation());

        setVisible(true);
    }

    private void performCalculation() {
        try {
            double area = Double.parseDouble(areaField.getText());
            String selection = (String) cropSelector.getSelectedItem();
            Crop selectedCrop;

            // Instantiate correct object based on selection
            if (selection.contains("Root")) {
                selectedCrop = new RootCrop(selection);
            } else {
                selectedCrop = new Grain(selection);
            }

            // Calculations
            double totalYield = selectedCrop.calculateYield(area);
            double totalRevenue = selectedCrop.calculateRevenue(totalYield);
            LocalDate harvestDate = LocalDate.now().plusDays(selectedCrop.getDaysToHarvest());

            // Display Results
            String message = String.format("Crop: %s\nProjected Yield: %.2f units\n" +
                            "Gross Revenue: $%.2f\nEstimated Harvest Date: %s",
                            selection, totalYield, totalRevenue, harvestDate.toString());
            
            JOptionPane.showMessageDialog(this, message, "Harvest Estimation", JOptionPane.INFORMATION_MESSAGE);

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid number for land area.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(HarvestEstimate::new);
    }
}
