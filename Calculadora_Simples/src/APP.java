

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JTextField;

public class APP extends JFrame implements ActionListener {
	private JTextField Campo1;
	private JTextField Campo2;
	private JTextField Campo3; 
	private JLabel numero;
	private JLabel dobro;
	private JLabel triplo;
	private JButton Calcular;
	
	public APP() {
		setLayout(null);
		
		Campo1 = new JTextField(20);
		Campo1.setBounds(10, 10, 100, 30 );
		add(Campo1);
		
		numero = new JLabel("número");
		numero.setBounds(120, 10, 100, 30);
		add(numero);
		
		Campo2 = new JTextField(20);
		Campo2.setBounds(10, 50, 100, 30 );
		add(Campo2);
		
		dobro = new JLabel("dobro");
		dobro.setBounds(120, 50, 100, 30);
		add(dobro);
		
		Campo3 = new JTextField(20);
		Campo3.setBounds(10, 90, 100, 30 );
		add(Campo3);
		
		triplo = new JLabel("triplo");
		triplo.setBounds(120, 90, 100, 30);
		add(triplo);
		
		Calcular = new JButton("Calcular");
		Calcular.setBounds(40, 130, 100, 50);
		Calcular.setActionCommand("Calcular");
		Calcular.addActionListener( this );
		add(Calcular);
	}



	public static void main(String[] args) {
		APP a = new APP();
		a.setSize(200,250);
		a.setVisible(true);

	}



	public void actionPerformed(ActionEvent arg0) {
		if ( arg0.getActionCommand().equalsIgnoreCase("Calcular") ) {
			String n1 = Campo1.getText();
			int num1 = Integer.parseInt( n1 );
			int Dobro = num1*2;
			int Triplo = num1*3;
			Campo2.setText("" + Dobro );
			Campo3.setText("" + Triplo);
		}}

}
