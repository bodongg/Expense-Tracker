package tess;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;
import javax.swing.*;
public class act11 extends JFrame {
private static final String FILE_NAME = "data.txt";
private static final String DELIMETER = "-";
private JTextField recieptnum, storename, totalcost;
act11() {
JLabel title = new JLabel("Expense Tracker");
title.setFont(new Font("Arial", Font.BOLD, 30));
add(title).setBounds(110,80,400,30);
JLabel num = new JLabel("Receipt Number");
num.setFont(new Font("Arial", Font.PLAIN, 22));
add(num).setBounds(110,150,200,20);
recieptnum = new JTextField();
recieptnum.setFont(new Font("Arial", Font.PLAIN, 24));
add(recieptnum).setBounds(110,170,340,50);
JLabel name = new JLabel("Store Name	");
name.setFont(new Font("Arial", Font.PLAIN, 22));
add(name).setBounds(110,240,200,20);
storename = new JTextField();
storename.setFont(new Font("Arial", Font.PLAIN, 24));
add(storename).setBounds(110,260,340,50);
JLabel cost = new JLabel("Total Cost");
cost.setFont(new Font("Arial", Font.PLAIN, 22));
add(cost).setBounds(110,330, 200, 20);
totalcost = new JTextField();
totalcost.setFont(new Font("Arial", Font.PLAIN, 24));
add(totalcost).setBounds(110,350,340,50);
JButton record = new JButton("Record All");
record.setFont(new Font("Arial", Font.PLAIN,20));
record.setBackground(Color.decode("#8BE78B"));
add(record).setBounds(110,430,150,50);
JButton view = new JButton("View All");
view.setFont(new Font("Arial",Font.PLAIN,20));
view.setBackground(Color.decode("#8BCEF7"));
add(view).setBounds(300,430,150,50);
JButton delete = new JButton("Delete All");
delete.setFont(new Font("Arial",Font.PLAIN,20));
delete.setBackground(Color.red);
add(delete).setBounds(200, 500,150,50);
record.addActionListener(new ActionListener() {
@Override
public void actionPerformed(ActionEvent e) {
recordReceipt();
}
});
view.addActionListener(new ActionListener() {
@Override
public void actionPerformed(ActionEvent e) {
showReceipt();
}
});
delete.addActionListener(new ActionListener() {
@Override
public void actionPerformed(ActionEvent e) {
deleteContents();
}
});
setSize(600, 700);
getContentPane().setBackground(Color.GRAY);
setLayout(null);
setDefaultCloseOperation(EXIT_ON_CLOSE);
setResizable(false);
setLocationRelativeTo(null);
setVisible(true);
}
private void recordReceipt() {
if(recieptnum.getText().isEmpty()) {
JOptionPane.showMessageDialog(null, "Please input the Receipt Number.");
return;
} else if(storename.getText().isEmpty()) {
JOptionPane.showMessageDialog(null, "Please input the Store Name.");
return;
} else if(totalcost.getText().isEmpty()) {
JOptionPane.showMessageDialog(null, "Please input the Total Cost.");
return;
}
try(FileWriter fw = new FileWriter(FILE_NAME, true);
BufferedWriter bw = new BufferedWriter(fw)){
String num = recieptnum.getText();
String name = storename.getText();
String cost = totalcost.getText();
bw.write(num + "\n" + name + "\n" + cost + "\n");
bw.newLine();
} catch (IOException x) {
x.printStackTrace();
}
JOptionPane.showMessageDialog(null, "Receipt Recorded Successfully");
clearFields();
}
private void showReceipt(){
try(BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
String line;
String file = null;
while((line = br.readLine()) != null) {
file += line + "\n";
}
JOptionPane.showMessageDialog(null, file);
} catch (IOException x) {
x.printStackTrace();
}
}
private void deleteContents(){
int input = JOptionPane.showConfirmDialog(null, "Are you sure you want to delete all records?");
if (input != 0){
return;
}
try(BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
}catch (IOException e){
e.printStackTrace();
}
JOptionPane.showMessageDialog(null, "All Records Successfully Deleted");
}
private void clearFields(){
recieptnum.setText("");
storename.setText("");
totalcost.setText("");
}
public static void main(String[] args) {
new act11();
}
}

