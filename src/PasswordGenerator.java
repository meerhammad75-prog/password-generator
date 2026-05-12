import java.awt.*;
import java.awt.event.*;
import java.awt.print.PrinterException;
import javax.swing.*;
public class PasswordGenerator{  
       int a=1;
    JFrame f3,f2;
	JCheckBox cb1,cb2,cb3,cb4;
	JLabel str,l1,l2,l3,l4,l5,lp1,rL,ls;
	String password,passwordStrength;
        JTextField resu,tf1;
        JButton b1;
        StringBuilder stb= new StringBuilder();
         String punctuations = "^$*.[]{}()?-\"!@#%&/\\,><':;|_~`";
		String lowercase = "abcdefghijklmnopqrstuvwxyz";
		String uppercase = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
		String numbers = "0123456789";
                JMenu menu1, menu2,menu4, menu5;
                JMenuBar mb2;
                JMenuItem x12,x22;      
    public PasswordGenerator(){ 
    JTable t = new JTable(52,3);
        t.setBounds(50, 100, 510, 400); t.setValueAt("DATE", 0, 0);
		t.setValueAt("PASSWORD STRENGTH", 0, 2);
		t.setValueAt("PASSWORD GENERATED", 0, 1);               
                passwordmanager aaa=new passwordmanager();
                aaa.f1.add(t);aaa.b4.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e) {
				for(int i = 1; i<52; i++){
				t.setValueAt("", i, 0);
				t.setValueAt("", i, 1);
				t.setValueAt("", i, 2);}}});
		aaa.b2.addActionListener(new ActionListener(){
	public void actionPerformed(ActionEvent e) {
		try {t.print();
		} catch (PrinterException e1) {
			e1.printStackTrace();		}}});
                aaa.f1.setVisible(false);     
			//Frame Password Generator  Starts here
			f2 = new JFrame("Final Project");
			//These are the objects of the ManuBar of Frame  Password Generator
			JMenuBar mb1=new JMenuBar();  
	        menu1=new JMenu("Password Generator");  
	        menu2=new JMenu("Password Manager");  
	        JMenuItem x1=new JMenuItem("OPEN");
	        JMenuItem x2=new JMenuItem("OPEN");
	        menu1.add(x1); menu2.add(x2);mb1.add(menu1);
		    mb1.add(menu2);
		    f2.setJMenuBar(mb1);
			//These are the content of the Frame Password Generator portion
			l1 = new JLabel("Password Length:");
			l1.setBounds(50, 50, 120, 20);
			tf1 = new JTextField();
			tf1.setBounds(200, 52, 100, 20);
			lp1 = new JLabel("(b/w 6-64)");
			lp1.setBounds(320, 52, 100, 20);
			rL = new JLabel("GENERATED PASSWORDS : ");
			rL.setBounds(500, 50, 200, 20);
			resu = new JTextField();
			resu.setBounds(500,70,300,30);
			resu.setEditable(false);
			ls = new JLabel("Password Strength : ");
			ls.setBounds(500,200,120,20);
			str = new JLabel();
			str.setBounds(500,220,200,30);
			l2 = new JLabel("Include Small Letters:");
			l2.setBounds(50, 100, 120, 20);
			cb1 = new JCheckBox("(e.g:abcd)");
			cb1.setBounds(200,100,100,20);
			l3 = new JLabel("Include Capital Letters:");
			l3.setBounds(50, 150, 120, 20);
			cb2 = new JCheckBox("(e.g:ABCD)");
			cb2.setBounds(200,150,100,20);
			l4 = new JLabel("Include Numbers:");
			l4.setBounds(50, 200, 120, 20);
			cb3 = new JCheckBox("(e.g:01234)");
			cb3.setBounds(200,200,100,20);
			l5 = new JLabel("Include Punctuations:");
			l5.setBounds(50, 250, 120, 20);
			cb4 = new JCheckBox("(e.g:!@#$%^)");
			cb4.setBounds(200,250,100,20);
			b1 = new JButton("Create Password(s)");
			b1.setBounds(160, 350, 160, 25);		    
			f2.add(l1);f2.add(tf1);f2.add(lp1);f2.add(ls);
			f2.add(rL);f2.add(resu);f2.add(str);
			f2.add(l2);f2.add(cb1);
			f2.add(l3);f2.add(cb2);
			f2.add(l4);f2.add(cb3);
			f2.add(l5);f2.add(cb4);
			f2.add(b1);
			f2.setSize(1100,700);
			f2.setLayout(null);
			f2.setVisible(true);
			f2.setDefaultCloseOperation(f2.EXIT_ON_CLOSE);//These actionListener is for the switching between the Frames
	//frame switching to password manager
       x2.addActionListener(new ActionListener () {
				public void actionPerformed(ActionEvent e) {
                                    aaa.f1.setVisible(true);
                                    f2.setVisible(false);}});
       		//For LowerCase
	            cb1.addActionListener(new ActionListener () {
	            	public void actionPerformed(ActionEvent e) {
	            		if(cb1.isSelected()){
	            			stb.append(lowercase);}}});
	          //For upperCase
	            cb2.addActionListener(new ActionListener () {
	            	public void actionPerformed(ActionEvent e) {
	            		if(cb2.isSelected()){
	            			stb.append(uppercase);}}});
	          //For Numbers
	            cb3.addActionListener(new ActionListener () {
	            	public void actionPerformed(ActionEvent e) {
	            		if(cb3.isSelected()){
	            			stb.append(numbers);}}});
	          //For Punctuations
	            cb4.addActionListener(new ActionListener () {
	            	public void actionPerformed(ActionEvent e) {
	            		if(cb4.isSelected()){
	            			stb.append(punctuations);}}});
//Portion for random Password Generation,for clearing the check boxes and showing password 
 b1.addActionListener(new ActionListener () {
	            	public void actionPerformed(ActionEvent e) {
                            if(!cb1.isSelected()&&!cb2.isSelected()&&!cb3.isSelected()&&!cb4.isSelected()){
                             JOptionPane.showMessageDialog(null, "no checkbox selected. please try again ","input error", JOptionPane.ERROR_MESSAGE );}
                            else{try{
	            	password="";	
	            	int passLength = Integer.parseInt(tf1.getText());
                        if(passLength>64 || passLength<6){
                        JOptionPane.showMessageDialog(null, "Invalid password length","input error", JOptionPane.ERROR_MESSAGE );}
                        else if(passLength<=64 && passLength>=6){
	            	for(int i =0 ; i<passLength ; i++){
	            		int rand = (int)(stb.length()*Math.random());
	            		password += String.valueOf(stb.charAt(rand));}
	            	resu.setText("PASSWORD : " + password );
	            if(cb1.isSelected()&&cb2.isSelected()&&cb3.isSelected()&&cb4.isSelected()) {
			passwordStrength="Very High";
    		str.setText(passwordStrength);
    		str.setVisible(true);
    		str.setForeground(Color.green);}
		else if (cb1.isSelected()&&cb2.isSelected()&&cb3.isSelected()) {
			passwordStrength="Good";
    		str.setText(passwordStrength);
    		str.setVisible(true);
    		str.setForeground(Color.yellow);}
		else if (cb1.isSelected()&&cb2.isSelected()&&cb4.isSelected()) {
			passwordStrength="Good";
    		str.setText(passwordStrength);
    		str.setVisible(true);
    		str.setForeground(Color.yellow);}else if(cb1.isSelected()&&cb3.isSelected()&&cb4.isSelected()) {
			passwordStrength="High";
    		str.setText(passwordStrength);
    		str.setVisible(true);
    		str.setForeground(Color.orange);}
		else if(cb2.isSelected()&&cb3.isSelected()&&cb4.isSelected()) {
			passwordStrength="High";
    		str.setText(passwordStrength);
    		str.setVisible(true);
    		str.setForeground(Color.orange);}
	else if(cb1.isSelected()&&cb2.isSelected()){	
    		passwordStrength = "Weak"; 
    		str.setText(passwordStrength);
    		str.setVisible(true);
    		str.setForeground(Color.red);}
		else if(cb1.isSelected()&&cb3.isSelected()){
    		passwordStrength = "Weak"; 
    		str.setText(passwordStrength);
    		str.setVisible(true);
    		str.setForeground(Color.red);}
		else if(cb1.isSelected()&&cb4.isSelected()){
    		passwordStrength = "Moderate";
    		str.setText(passwordStrength);
    		str.setVisible(true);
    		str.setForeground(Color.black);}
		else if(cb2.isSelected()&&cb3.isSelected()) {
    		passwordStrength = "Moderate";
    		str.setText(passwordStrength);
    		str.setVisible(true);
    		str.setForeground(Color.black);}
		else if(cb2.isSelected()&&cb4.isSelected()) {
    		passwordStrength = "Moderate"; 
    		str.setText(passwordStrength);
    		str.setVisible(true);
    		str.setForeground(Color.black);}
		else if(cb3.isSelected()&&cb4.isSelected()) {
    		passwordStrength="Good";
    		str.setText(passwordStrength);
    		str.setVisible(true);
    		str.setForeground(Color.yellow);}
	else if(cb2.isSelected()){
		passwordStrength = "Too weak"; 
		str.setText(passwordStrength);
		str.setVisible(true);
		str.setForeground(Color.red);}
	else if(cb1.isSelected()) { 
    	passwordStrength="Too weak";
		str.setText(passwordStrength);
		str.setVisible(true);
		str.setForeground(Color.red);}
	else if(cb3.isSelected()) {
		passwordStrength = "Too weak"; 
		str.setText(passwordStrength);
		str.setVisible(true);
		str.setForeground(Color.red);}
	else if(cb4.isSelected()){
		passwordStrength = "Too weak"; 
		str.setText(passwordStrength);
		str.setVisible(true);
		str.setForeground(Color.red);
	} t.setValueAt(" Jan, 2023", a,0 ); t.setValueAt(password, a,1 );
            		t.setValueAt(passwordStrength, a,2 );
                        ++a;}
                        stb.setLength(0);
	       	     cb1.setSelected(false);
	            	cb2.setSelected(false);
	            	cb3.setSelected(false);
	            	cb4.setSelected(false);   	
                        }catch(NumberFormatException ae){
                         JOptionPane.showMessageDialog(null, "ERROR "+ae.getMessage(),"input error", JOptionPane.ERROR_MESSAGE );  }}}});}


                         }