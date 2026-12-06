package www.cibertec;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.JLabel;
import javax.swing.JComboBox;
import javax.swing.JButton;
import javax.swing.JScrollPane;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JTextArea;

public class Ejercicio02 {

	private JFrame frmLibreriaHugo;
	private JLabel lblNewLabel;
	private JLabel lblNewLabel_1;
	private JComboBox comboBox;
	private JTextField textField;
	private JButton btnNewButton;
	private JButton btnNewButton_1;
	private JScrollPane scrollPane;
	private JTextArea textArea;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Ejercicio02 window = new Ejercicio02();
					window.frmLibreriaHugo.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public Ejercicio02() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frmLibreriaHugo = new JFrame();
		frmLibreriaHugo.setTitle("Libreria Hugo");
		frmLibreriaHugo.setBounds(100, 100, 450, 300);
		frmLibreriaHugo.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmLibreriaHugo.getContentPane().setLayout(null);
		
		lblNewLabel = new JLabel("Marca");
		lblNewLabel.setBounds(10, 11, 75, 14);
		frmLibreriaHugo.getContentPane().add(lblNewLabel);
		
		lblNewLabel_1 = new JLabel("Cantidad");
		lblNewLabel_1.setBounds(10, 36, 75, 14);
		frmLibreriaHugo.getContentPane().add(lblNewLabel_1);
		
		comboBox = new JComboBox();
		comboBox.setModel(new DefaultComboBoxModel(new String[] {"Stanford", "Alpha", "Justus", "Loro"}));
		comboBox.setBounds(95, 7, 185, 22);
		frmLibreriaHugo.getContentPane().add(comboBox);
		
		textField = new JTextField();
		textField.setBounds(95, 33, 185, 20);
		frmLibreriaHugo.getContentPane().add(textField);
		textField.setColumns(10);
		
		btnNewButton = new JButton("Procesar");
		btnNewButton.setBounds(335, 7, 89, 23);
		frmLibreriaHugo.getContentPane().add(btnNewButton);
		
		btnNewButton_1 = new JButton("Borrar");
		btnNewButton_1.setBounds(335, 32, 89, 23);
		frmLibreriaHugo.getContentPane().add(btnNewButton_1);
		
		scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 61, 414, 193);
		frmLibreriaHugo.getContentPane().add(scrollPane);
		
		textArea = new JTextArea();
		scrollPane.setViewportView(textArea);
	}

}
