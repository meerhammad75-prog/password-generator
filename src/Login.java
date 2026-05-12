import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
public class Login {public Login(){
   JTextField tf1;
JLabel l1,label;
JPasswordField value;
Font ab=new Font("Ariel",Font.BOLD,14);
label=new JLabel ("Password Generator Login System");
label.setBounds(100,40,250,30);
label.setFont(ab);
JFrame f= new JFrame ("Final project");
l1=new JLabel("Username");
l1.setBounds(50,140,150,20);
l1.setFont(ab);
f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
tf1=new JTextField();
tf1.setBounds(150,140,150,20);
JLabel l4= new JLabel ("Password");
l4. setBounds(50,240,150,20);
l4.setFont(ab);
value= new JPasswordField();
value.setBounds(150,240,150,20);;
JButton b1=new JButton ("Login");
b1.setBounds(140,340,100,30);
f.add(tf1);f.add(l1); f.add(value);
f.add(l4);f.add(b1);f.setSize(500,500);f.setLayout(null);f.setVisible(true);
f.add(label);
b1.addActionListener(new ActionListener() {
public void actionPerformed (ActionEvent e) {
    String password= new String(value.getPassword());
String username=tf1.getText();
    if(username.equals("oop")&& password.equals("oop123")){
        f.setVisible(false);
        new PasswordGenerator();}
else{
JOptionPane.showMessageDialog(f, "Invalid login","login error", JOptionPane.ERROR_MESSAGE );}}});}
 public static void main(String[] args) {
        new Login();
    }}