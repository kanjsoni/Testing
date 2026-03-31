import java.awt.event.*;
import javax.swing.*;

public class Swing1 {
    public static void main(String[] args) {
        new Myapp();
    }
    
}

class Myapp{
    JFrame f1;
    JLabel l1, l2;
    JTextField t1;
    JButton b1;
    Myapp(){
        f1 = new JFrame();
        f1.setSize(600,400);
        f1.setLayout(null);
        f1.setTitle("My First App");
        l1= new JLabel("Enter your name");
        l1.setBounds(20, 20, 200,30);
        f1.add(l1);
        l2 = new JLabel(" ");
        l2.setBounds(20, 60, 300, 30);
        f1.add(l2);
        t1 = new JTextField(10);
        t1.setBounds(200, 20, 100, 30);
        f1.add(t1);
        
        f1.add(t1);
        b1 = new JButton("Show");
        b1.setBounds(100, 100, 100, 30);
        f1.add(b1);
        b1.addActionListener(new ActionListener() {
            public void actionPerformed (ActionEvent e){
                String name= t1.getText();
                l2.setText("I am "+ name);

            }
        });
    f1.setVisible(true);

    }
}
