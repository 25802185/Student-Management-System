package com.roadjava.student;
import javax.swing.*;
import java.awt.*;
import java.net.URL;

public class FlowLayoutTest extends JFrame{
    JPanel jPanel = new JPanel(new FlowLayout(FlowLayout.LEFT,89,20));
    JButton btn1 = new JButton("按钮1");
    JButton btn2 = new JButton("按钮2");
    JButton btn3 = new JButton("按钮3");
    JButton btn4 = new JButton("按钮4");
    JButton btn5 = new JButton("按钮5");
    JButton btn6 = new JButton("按钮6");
    JButton btn7 = new JButton("按钮7");
    JButton btn8 = new JButton("按钮8");
    JButton btn9 = new JButton("按钮9");
    public FlowLayoutTest(){
        super("测试流式布局");
        Container contentPane = getContentPane();
        jPanel.add(btn1);
        jPanel.add(btn2);
        jPanel.add(btn3);
        jPanel.add(btn4);
        jPanel.add(btn5);
        jPanel.add(btn6);
        jPanel.add(btn7);
        jPanel.add(btn8);
        jPanel.add(btn9);

        contentPane.add(jPanel);

        setSize(800, 600);
        setVisible(true);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    public static void main(String[] args) {
        new FlowLayoutTest();
    }

}
