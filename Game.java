package game;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import java.awt.Color;
import java.awt.Font;
import javax.swing.UIManager;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.ImageIcon;
import javax.swing.JTextField;

public class Game extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	public JButton[] j;
	public JLabel[] l;
	private JTextField t2;
	private JTextField t1;
	
	
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Game frame = new Game();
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
	public Game() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 651, 503);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		j=new JButton[5];
		l=new JLabel[5]; 
		
		
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		
		t1 = new JTextField();
		t1.setFont(new Font("Tahoma", Font.BOLD, 11));
		t1.setBounds(507, 428, 130, 28);
		contentPane.add(t1);
		t1.setColumns(10);
		t2 = new JTextField();
		t2.setFont(new Font("Tahoma", Font.BOLD, 11));
		t2.setBounds(507, 198, 130, 28);
		contentPane.add(t2);
		t2.setColumns(10);
		
		JButton skipbutton = new JButton("Skip");
		skipbutton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(Handler.current<=4) {
				Handler.current++;
				JOptionPane.showMessageDialog(null,"you are Skipping "+Handler.current+" round");
			}
				else {
					JOptionPane.showMessageDialog(null,"Turn is Over!!");
				}
			}
		});
		skipbutton.setFont(new Font("Tahoma", Font.BOLD, 10));
		skipbutton.setBounds(240, 428, 110, 28);
		contentPane.add(skipbutton);
		
		
		
		// array for label
		for(int i=0;i<5;i++) {
			
			 l[i] = new JLabel("label"+(i+1));
			l[i].setFont(new Font("Tahoma", Font.PLAIN, 7));
			l[i].setForeground(new Color(0, 0, 0));
			l[i].setBackground(new Color(240, 240, 240));
			l[i].setHorizontalAlignment(SwingConstants.CENTER);
			l[i].setBounds(100*i, 82, 74, 85);
			contentPane.add(l[i]);
			
			
		}

	// array for button
		for(int i=0;i<5;i++) {
			j[i] = new JButton("Card "+(i+1));
			j[i].addActionListener(new Handler(j[i],l[i],i,t1,t2));
			j[i].setBounds(100*i, 260, 85, 91);
			
			contentPane.add(j[i]);
		}
		
		
		
		
		
		
	}
}
