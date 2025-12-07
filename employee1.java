import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
public class employee1 extends JFrame implements ActionListener{
JLabel l1,l2;
JTextField t1;
JPasswordField t2;
JButton b1,b2;
employee1()
{
super("***EMPLOYEE MANAGEMENT SYSTEM***");
l1 = new JLabel("Username");
l1.setBounds(40 , 20 , 100 , 30 );
add(l1);
l2 = new JLabel("Password");
l2.setBounds(40 , 70 , 100 , 30 );
add(l2);
t1 = new JTextField();
t1.setBounds(150 , 20 , 150 , 30);
add(t1);
t2 = new JPasswordField();
t2.setBounds(150 , 70 , 150 , 30);
add(t2);
b1 = new JButton("Login");
b1.setBounds(40 , 150 , 120 , 30 );
b1.addActionListener(this);
add(b1);
setLayout(null);
setBounds(500, 300, 600, 250);
setVisible(true);
}
public void actionPerformed(ActionEvent ae){
if(t1.getText().equals("Punam") && t2.getText().equals("Patil"))
{
Home h=new Home();
}
}
public static void main(String[] args){
new employee1();
}
}
class Home extends JFrame implements ActionListener
{     JLabel l1;
JTabbedPane tp;
JPanel p1,p2;
//for p1
JLabel l2,l3,l4;
JTextField t1,t2;
JPanel employee;
JButton b2;
//for t
JLabel b;
JTextField q1,q2,q3,q4,q5;
JLabel bf1,bf2,bf3,bf4,bf5;
JTextArea taItems;
Home()
{
setSize(1100,700);
setLocation(140,80);
setVisible(true);
setLayout(null);
l1=new JLabel("Welcome To Employee Management System...!!");
l1.setFont(new Font("Serif",Font.BOLD,30));
l1.setBounds(400,10,800,40);
add(l1);
//tabbed pane
p1=new JPanel();
p1.setLayout(null);
p2=new JPanel();
p2.setLayout(null);
tp=new JTabbedPane();
tp.setBounds(50,80,1000,500);
tp.add("Employee Details",p1);
tp.add("Company Information",p2);
add(tp);
//bill
taItems=new JTextArea("Enter the information of company  if you have before worked or experience of a particular company ", 50,50);
taItems.setFont(new Font("Serif",Font.BOLD,14));
taItems.setBounds(50,80,700,300);
taItems.setEditable(true);
p2.add(taItems);
//employee panel
employee=new JPanel();
employee.setLayout(null);
employee.setBounds(350,30,400,450);
p1.add(employee);
b=new JLabel("Employee  Details");
b.setFont(new Font("Serif",Font.BOLD,15));
b.setBounds(150,20,150,30);
employee.add(b);
//Enter details
bf1=new JLabel("Name  ");
bf1.setBounds(50,100,200,30);
employee.add(bf1);
q1=new JTextField();;
q1.setBounds(250,100,150,30);
employee.add(q1);
bf2=new JLabel("Phone  ");
bf2.setBounds(50,150,200,30);
employee.add(bf2);
q2=new JTextField();
q2.setBounds(250,150,150,30);
employee.add(q2);
bf3=new JLabel("Address  ");
bf3.setBounds(50,200,200,30);
employee.add(bf3);
q3=new JTextField();
q3.setBounds(250,200,150,30);
employee.add(q3);
bf4=new JLabel("Email  ");
bf4.setBounds(50,250,200,30);
employee.add(bf4);
q4=new JTextField();
q4.setBounds(250,250,150,30);
employee.add(q4);
bf5=new JLabel("DOB ");
bf5.setBounds(50,300,200,30);
employee.add(bf5);
q5=new JTextField();
q5.setBounds(250,300,150,30);
employee.add(q5);
b2=new JButton("Submit");
b2.setBounds(450,400,100,40);
b2.addActionListener(this);
p1.add(b2);
}
public void actionPerformed(ActionEvent ae)
{
JOptionPane.showMessageDialog(this,"Check on terminal");
System.out.println(".......................................");
System.out.println(".......................................");
System.out.println(".......................................");
System.out.println("...You Have Submitted The Form Sucessfully...");
System.out.println(".......................................");
System.out.println(".......................................");
System.out.println(".......................................");

}
}
