package first;
import javax.swing.*;
import java.awt.event.*;
public class login implements ActionListener {
  JFrame f;
  JLabel l1,l2;
  JTextField t1,t2;
  JButton b1;
  public login()
  {
	  f= new JFrame ("login");
	  f.setSize(500,500);
	  f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	  f.setLayout(null);
	  l1= new JLabel("USERNAME");
	  l1.setBounds(100,100,100,50);
	  
	  l2= new JLabel("PASSWORD");
	  l2.setBounds(100,175,100,50);
	  
	  t1= new JTextField(10);
	  t1.setBounds(250,100,100,50);
	  
	  t2= new JTextField(10);
	  t2.setBounds(250,175,100,50);
	  b1= new JButton("login");
	  
	  b1.setBounds(100,300,100,50);
	  b1.addActionListener(this);
	  f.add(l1);f.add(l2);f.add(t1); f.add(t2);f.add(b1);
	  f.setVisible(true);
	}
  public static void main(String args[])
  {
	  login ob= new login();
  }
@Override
public void actionPerformed(ActionEvent e) {
	String s1=t1.getText();
	String s2=t2.getText();
	if(s1.equals("abc") && s2.equals("123") )
	 new tictac();
	else
		JOptionPane.showMessageDialog(null,"INVALD USERNAME OR PASSWORD");
		
		
		
	
}
}