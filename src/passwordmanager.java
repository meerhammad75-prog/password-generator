import java.awt.event.*;
import javax.swing.*;
public class passwordmanager {JFrame f1;JButton b4,b2;
    public passwordmanager(){
    //Frame Password Manager  Starts here
		 f1 = new JFrame("Final project");
		 //These are the objects of the ManuBar of Frame  Password Manager
		JMenuBar mb2=new JMenuBar();  
      JMenu  menu4=new JMenu("Password Generator");  
       JMenu menu5=new JMenu("Password Manager");  
       JMenuItem x12=new JMenuItem("OPEN");
        JMenuItem x22=new JMenuItem("OPEN");
        menu4.add(x12); menu5.add(x22);
	     b2 = new JButton("Print Record");
		b2.setBounds(55, 510, 120, 30);
		 b4 = new JButton("Delete Record");
                 		b4.setBounds(300, 510, 120, 30);
        mb2.add(menu4);
	    mb2.add(menu5);
	    f1.setJMenuBar(mb2);
	  f1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	    f1.add(b2);  f1.add(b4);
        f1.setSize(800,800);
        f1.setLayout(null);
		f1.setVisible(true);
                x12.addActionListener(new ActionListener () {
				public void actionPerformed(ActionEvent e) {
                         new PasswordGenerator();
                       f1.setVisible(false);}});}}