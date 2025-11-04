package org.example.my_first_ui;

import javax.swing.*;
import java.awt.*;
import java.util.Scanner;

public class MyFirstUIApp extends JFrame {


    JButton okBtn=new JButton("OK");
    public MyFirstUIApp(String title)  {
        super(title);
        this.getContentPane().add(okBtn);
        this.getContentPane().setSize(640,480);
        this.getContentPane().setVisible(true);
        okBtn.addActionListener(e->{
            JOptionPane.showMessageDialog(MyFirstUIApp.this,"Welcome to the amazing world of Java");

        });

    }

    public static void main(String[] args) {


           var frame=new MyFirstUIApp("Ambik , Kaushik are speaking!");
           frame.setSize(640,480);
           frame.setVisible(true);
           frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
