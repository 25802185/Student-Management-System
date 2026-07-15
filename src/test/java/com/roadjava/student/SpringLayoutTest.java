package com.roadjava.student;
import javax.swing.*;
import java.awt.*;

public class SpringLayoutTest extends JFrame{
    SpringLayout springLayout = new SpringLayout();
    JPanel jPanel = new JPanel(springLayout);

    JLabel titleLabel = new JLabel("文章标题:");
    JTextField titleTxt = new JTextField();
    JLabel authorLabel = new JLabel("作者:");
    JTextField authorTxt = new JTextField();
    JLabel contentLabel = new JLabel("请输入内容:");
    JTextArea contentTxt = new JTextArea();

    public SpringLayoutTest(){
        super("测试弹性布局");
        Container contentPane = getContentPane();
        titleTxt.setPreferredSize(new Dimension(200,30));
        authorTxt.setPreferredSize(new Dimension(200,30));
        contentTxt.setPreferredSize(new Dimension(200,100));

        jPanel.add(titleLabel);
        jPanel.add(titleTxt);
        jPanel.add(authorLabel);
        jPanel.add(authorTxt);
        jPanel.add(contentLabel);
        jPanel.add(contentTxt);
        contentPane.add(jPanel);



        Spring titleLabelW = Spring.width(titleLabel);
        Spring TitleTxtW = Spring.width(titleTxt);
        Spring spaceWidth = Spring.constant(20);
        Spring childWidth = Spring.sum(Spring.sum(titleLabelW,spaceWidth),TitleTxtW);
        Spring containerHeight =Spring.height(jPanel);
        int offsetX = childWidth.getValue()/2;


        SpringLayout.Constraints titleLabelC = springLayout.getConstraints(titleLabel);
        springLayout.putConstraint(SpringLayout.WEST,titleLabel,-offsetX,SpringLayout.HORIZONTAL_CENTER,jPanel);
        springLayout.putConstraint(SpringLayout.NORTH,titleLabel,150,SpringLayout.NORTH,jPanel);

        springLayout.putConstraint(SpringLayout.WEST,titleTxt,40,SpringLayout.EAST,titleLabel);
        springLayout.putConstraint(SpringLayout.NORTH,titleTxt,-3,SpringLayout.NORTH,titleLabel);

        springLayout.putConstraint(SpringLayout.EAST,authorLabel,0,SpringLayout.EAST,titleLabel);
        springLayout.putConstraint(SpringLayout.NORTH,authorLabel,50,SpringLayout.NORTH,titleLabel);

        springLayout.putConstraint(SpringLayout.WEST,authorTxt, 40,SpringLayout.EAST,authorLabel);
        springLayout.putConstraint(SpringLayout.NORTH,authorTxt,-3,SpringLayout.NORTH,authorLabel);

        springLayout.putConstraint(SpringLayout.EAST,contentLabel,0,SpringLayout.EAST,authorLabel);
        springLayout.putConstraint(SpringLayout.NORTH,contentLabel,40,SpringLayout.NORTH,authorLabel);

        springLayout.putConstraint(SpringLayout.WEST,contentTxt,40,SpringLayout.EAST,contentLabel);
        springLayout.putConstraint(SpringLayout.NORTH,contentTxt,0,SpringLayout.NORTH,contentLabel);

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(800, 600);
        setVisible(true);
        setLocationRelativeTo(null);
    }

    public static void main(String[] args){
        new SpringLayoutTest();
    }
}