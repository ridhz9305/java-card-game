package game;

import java.awt.Image;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class Handler implements ActionListener {
   private   JButton b;
     private JLabel l;
     private JTextField t1,t2;
   public int num;
     public static int playerPoints=0;
     public static int computerPoints=0;
     public static int current=0;
     public int buttonIndex;
    public String r=" ";
     
    
	Handler(JButton b,JLabel l,int buttonIndex,JTextField t1,JTextField t2 ){
		this.b=b;
		this.l=l;
		this.t1=t1;
		this.t2=t2;
		this.buttonIndex=buttonIndex;
	}
	public JButton getB() {
		return b;
	}
	public void setB(JButton b) {
		this.b = b;
	}
	public JLabel getL() {
		return l;
	}
	public void setL(JLabel l) {
		this.l = l;
		
	}
	public void actionPerformed(ActionEvent e) {
		
		if(buttonIndex==current) {
		// For Player
		num=(int)(Math.random()*13)+1;
		b.setIcon(new ImageIcon(new javax.swing.ImageIcon(getClass().getResource("/game/image/" +num+".jpg")).getImage().getScaledInstance(b.getWidth(),b.getHeight(), Image.SCALE_SMOOTH)));
		playerPoints+=num;
		
		
		
		t1.setText(" Player Points "+playerPoints);
		if(playerPoints>33) {
			r="Computer wins with :"+computerPoints;
			JOptionPane.showMessageDialog(null, r);
			return;
		}
		//For Computer
		num=(int)(Math.random()*13)+1;
		l.setIcon(new ImageIcon(new javax.swing.ImageIcon(getClass().getResource("/game/image/" +num+".jpg")).getImage().getScaledInstance(l.getWidth(),l.getHeight(), Image.SCALE_SMOOTH)));
		computerPoints+=num;
		
		t2.setText("computer Points "+computerPoints);
		if(computerPoints>33) {
			r="player wins with : "+playerPoints;
			JOptionPane.showMessageDialog(null, r);
			return;
		}
		
		current++;
		
		
		if(current>4 ) {
			if(playerPoints>33 && computerPoints>33) {
				r="It is Draw Because Both have points above 33!!";
			}
			else if(playerPoints>computerPoints) {
				r="Player wins with : "+playerPoints;
			}
			else if(computerPoints>playerPoints) {
				r="computer wins with : "+computerPoints;
			}
			else if(playerPoints==computerPoints) {
				r= "It's A Draw!!";
			}
		JOptionPane.showMessageDialog(null, r);
		return;
		}
		}
	
	}
	
}

