package com.roadjava.student;

import javax.swing.*;
import java.awt.*;
import java.net.URL;

public class BorderLayoutTest extends JFrame{
    JButton northBtn = new JButton("北边的按钮");
    JLabel southLabel = new JLabel("南边的标签");
    JRadioButton westRadioBtn = new JRadioButton("男");
    JTextArea eastArea = new JTextArea();
    JButton centerBtn = new JButton("中间的按钮");
    public BorderLayoutTest(){
        //容器组件：jframe,jpanel,jbutton,jlabel,jtextfield
        super("测试边界布局");

        Container contentPane = getContentPane();
        contentPane.setLayout(new BorderLayout());
        contentPane.add(northBtn,BorderLayout.NORTH);
        contentPane.add(southLabel,BorderLayout.SOUTH);
        contentPane.add(westRadioBtn,BorderLayout.WEST);
        westRadioBtn.setPreferredSize(new Dimension(200,0));
        contentPane.add(eastArea,BorderLayout.EAST);
        contentPane.add(centerBtn);


        setSize(800, 600);
        setVisible(true);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);
    }

    public static void main(String[] args) {
        new BorderLayoutTest();
    }
}
