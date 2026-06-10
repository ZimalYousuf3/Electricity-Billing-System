import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


public class GUI extends JFrame implements ActionListener {
	JLabel name, consumerType, units, bill ;
	JTextField name1, units1 ;
	JComboBox <String> type;
	JButton calculate;
	JTextArea summary ;
	

	public GUI() {
		
		setTitle (" Electricity Billing System ");
		setSize (250, 400);
		setLayout(new GridLayout (6, 4, 15, 15));
		
		// Setting Labels
		name = new JLabel (" Enter name: ");
		consumerType = new JLabel (" Select consumer type: ");
		units = new JLabel (" Enter units consumed: ");
		bill = new JLabel ();
		
		// Setting Text Fields
		name1 = new JTextField ();
		units1 = new JTextField ();
		
		summary = new JTextArea ();
		
		// Setting Combo Box
		type = new JComboBox <> (new String [] { "Residential", "Commercial", "Industrial" });
		
		// Setting Button
		calculate = new JButton ("Calculate");
		
		// Adding
		add (name); add (name1);
		add (consumerType); add (type);
		add (units); add (units1);
		add(calculate); add (bill);
		add(summary);
		
		calculate.addActionListener(this);
		
		setVisible(true);
	}

	public static void main(String[] args) {
		new GUI();

	}

	@Override
	public void actionPerformed(ActionEvent e) {
		
		String consumerName = name1.getText();
		int unitsConsumed = Integer.parseInt(units1.getText());
		String consumerType = (String) type.getSelectedItem();
		double totalBill = 0.0 ;
		
		if (consumerType.equals("Residential")) {
			
			Residential c1 = new Residential (consumerName, unitsConsumed);
			totalBill = c1.calculateBill();
			bill.setText(String.valueOf(totalBill));
			
		}
		
		else if (consumerType.equals("Commercial")) {
			
			Commercial c2 = new Commercial (consumerName, unitsConsumed);
			totalBill = c2.calculateBill();
			bill.setText(String.valueOf(totalBill));
			
		}
		
		else if (consumerType.equals("Industrial")) {
			
        	Industrial c3 = new Industrial (consumerName, unitsConsumed);
        	totalBill = c3.calculateBill();
			bill.setText(String.valueOf(totalBill));
			
		}
		
		summary.setText (
				"============ Billing Summary =========== \n" +
				" Consumer Name: " + consumerName + "\n" +
				" Consumer Type: " + consumerType + "\n" +		
				" Units consumed: " + unitsConsumed + "\n" +
				" Total Bill: Rs." + String.format( "%.2f" , totalBill) + "\n"
	             );
		
	}

}
