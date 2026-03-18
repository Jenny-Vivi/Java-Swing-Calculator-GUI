package ups.edu.vista;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import java.awt.Font;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Calcular extends JFrame {
	private double num=0;
	private byte operacion;

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtPantalla;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Calcular frame = new Calcular();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public Calcular() {
		setTitle("CALCULADORA BASICA");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 502, 382);
		contentPane = new JPanel();
		contentPane.setToolTipText("");
		contentPane.setBackground(Color.CYAN);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		txtPantalla = new JTextField();
		txtPantalla.setBounds(112, 30, 275, 38);
		txtPantalla.setEditable(false);
		txtPantalla.setFont(new Font("Tahoma", Font.PLAIN, 12));
		txtPantalla.setHorizontalAlignment(SwingConstants.RIGHT);
		txtPantalla.setText("0");
		contentPane.add(txtPantalla);
		txtPantalla.setColumns(10);
		
		JButton btn7 = new JButton("7");
		btn7.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				//si la pantalla tiene un 0 ponga el 7 sino concatene el 7
				if(Double.parseDouble(txtPantalla.getText())==0) {
					txtPantalla.setText("7");
				}else {
					txtPantalla.setText(txtPantalla.getText()+"7");
				}
				
				
			}
		});
		btn7.setBounds(89, 103, 61, 56);
		btn7.setFont(new Font("Tahoma", Font.PLAIN, 12));
		contentPane.add(btn7);
		
		JButton btn8 = new JButton("8");
		btn8.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(Double.parseDouble(txtPantalla.getText())==0) {
					txtPantalla.setText("8");
				}else {
					txtPantalla.setText(txtPantalla.getText()+"8");
				}
				
			}
		});
		btn8.setBounds(160, 103, 61, 56);
		btn8.setFont(new Font("Tahoma", Font.PLAIN, 12));
		contentPane.add(btn8);
		
		JButton btn9 = new JButton("9");
		btn9.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(Double.parseDouble(txtPantalla.getText())==0) {
					txtPantalla.setText("9");
				}else {
					txtPantalla.setText(txtPantalla.getText()+"9");
				}
				
			}
			
		});
		btn9.setBounds(241, 103, 61, 56);
		btn9.setFont(new Font("Tahoma", Font.PLAIN, 12));
		contentPane.add(btn9);
		
		JButton btn4 = new JButton("4");
		btn4.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(Double.parseDouble(txtPantalla.getText())==0) {
					txtPantalla.setText("4");
				}else {
					txtPantalla.setText(txtPantalla.getText()+"4");
				}
			}
		});
		btn4.setBounds(89, 170, 61, 56);
		btn4.setFont(new Font("Tahoma", Font.PLAIN, 12));
		contentPane.add(btn4);
		
		JButton btn5 = new JButton("5");
		btn5.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(Double.parseDouble(txtPantalla.getText())==0) {
					txtPantalla.setText("5");
				}else {
					txtPantalla.setText(txtPantalla.getText()+"5");
				}
			}
			
		});
		btn5.setBounds(160, 173, 61, 56);
		btn5.setFont(new Font("Tahoma", Font.PLAIN, 12));
		contentPane.add(btn5);
		
		JButton btn6 = new JButton("6");
		btn6.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(Double.parseDouble(txtPantalla.getText())==0) {
					txtPantalla.setText("6");
				}else {
					txtPantalla.setText(txtPantalla.getText()+"6");
				}
			}
		});
		btn6.setBounds(241, 173, 61, 56);
		btn6.setFont(new Font("Tahoma", Font.PLAIN, 12));
		contentPane.add(btn6);
		
		JButton btn1 = new JButton("1");
		btn1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(Double.parseDouble(txtPantalla.getText())==0) {
					txtPantalla.setText("1");
				}else {
					txtPantalla.setText(txtPantalla.getText()+"1");
				}
			}
		});
		btn1.setBounds(89, 243, 61, 56);
		btn1.setFont(new Font("Tahoma", Font.PLAIN, 12));
		contentPane.add(btn1);
		
		JButton btn2 = new JButton("2");
		btn2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(Double.parseDouble(txtPantalla.getText())==0) {
					txtPantalla.setText("2");
				}else {
					txtPantalla.setText(txtPantalla.getText()+"2");
				}
			}
		});
		btn2.setBounds(160, 243, 61, 56);
		btn2.setFont(new Font("Tahoma", Font.PLAIN, 12));
		contentPane.add(btn2);
		
		JButton btn3 = new JButton("3");
		btn3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(Double.parseDouble(txtPantalla.getText())==0) {
					txtPantalla.setText("3");
				}else {
					txtPantalla.setText(txtPantalla.getText()+"3");
				}
			}
		});
		btn3.setBounds(241, 243, 61, 56);
		btn3.setFont(new Font("Tahoma", Font.PLAIN, 12));
		contentPane.add(btn3);
		
		JButton btn0 = new JButton("0");
		btn0.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(Double.parseDouble(txtPantalla.getText())==0) {
					txtPantalla.setText("0");
				}else {
					txtPantalla.setText(txtPantalla.getText()+"0");
				}
			}
		});
		btn0.setFont(new Font("Tahoma", Font.PLAIN, 12));
		btn0.setBounds(160, 311, 61, 56);
		contentPane.add(btn0);
		
		JButton btnsuma = new JButton("+");
		btnsuma.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				num=Double.parseDouble(txtPantalla.getText());
				txtPantalla.setText("0");
				operacion=1;
			}
		});
		btnsuma.setFont(new Font("Tahoma", Font.PLAIN, 12));
		btnsuma.setBounds(326, 103, 61, 56);
		contentPane.add(btnsuma);
		
		JButton btnmenos = new JButton("-");
		btnmenos.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				num=Double.parseDouble(txtPantalla.getText());
				txtPantalla.setText("0");
				operacion=2;
			}
		});
		btnmenos.setFont(new Font("Tahoma", Font.PLAIN, 12));
		btnmenos.setBounds(326, 173, 61, 56);
		contentPane.add(btnmenos);
		
		JButton btnPor = new JButton("*");
		btnPor.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				num=Double.parseDouble(txtPantalla.getText());
				txtPantalla.setText("0");
				operacion=3;
			}
		});
		btnPor.setFont(new Font("Tahoma", Font.PLAIN, 12));
		btnPor.setBounds(326, 243, 61, 56);
		contentPane.add(btnPor);
		
		JButton btndividir = new JButton("/");
		btndividir.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				num=Double.parseDouble(txtPantalla.getText());
				txtPantalla.setText("0");
				operacion=4;
			}
		});
		btndividir.setFont(new Font("Tahoma", Font.PLAIN, 12));
		btndividir.setBounds(326, 311, 61, 56);
		contentPane.add(btndividir);
		
		JButton btnCe = new JButton("CE");
		btnCe.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				txtPantalla.setText("0");
				num=0;
				
			}
		});
		btnCe.setFont(new Font("Tahoma", Font.PLAIN, 12));
		btnCe.setBounds(10, 173, 61, 56);
		contentPane.add(btnCe);
		
		JButton btnNewButton_15 = new JButton("=");
		btnNewButton_15.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				switch (operacion) {
				case 1: //sumar
					num+=Double.parseDouble(txtPantalla.getText());
					txtPantalla.setText(String.valueOf(num));
					break;
				case 2:
					num-=Double.parseDouble(txtPantalla.getText());
					txtPantalla.setText(String.valueOf(num));
					break;
				case 3:
					num*=Double.parseDouble(txtPantalla.getText());
					txtPantalla.setText(String.valueOf(num));
					break;
				case 4:
					if(Double.parseDouble(txtPantalla.getText())==0) {
						txtPantalla.setText("Err");
					}else {
						num/=Double.parseDouble(txtPantalla.getText());
						txtPantalla.setText(String.valueOf(num));
						break;
						
					}
					break;
					
				}
				
				}
				
			
		});
		btnNewButton_15.setFont(new Font("Tahoma", Font.PLAIN, 12));
		btnNewButton_15.setBounds(415, 173, 61, 56);
		contentPane.add(btnNewButton_15);
	}
}
