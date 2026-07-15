package com.roadjava.student;
import javax.swing.*;
import java.awt.*;
import java.net.URL;

public class JframeTest extends JFrame{
    JButton jButton;

    public JframeTest(){
        //容器组件：jframe,jpanel,jbutton,jlabel,jtextfield
        super("窗口");
        jButton = new JButton("确定");
        Container contentPane = getContentPane();
        contentPane.add(jButton);

        URL resource = JframeTest.class.getClassLoader().getResource("image1.jpg");
        Image image = new ImageIcon(resource).getImage();
        setIconImage(image);

        setSize(800, 600);
        setVisible(true);
        //居中
        //setLocationRelativeTo(null);
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int offsetX = (screenSize.width - getWidth()) / 2;
        int offsetY = (screenSize.height - getHeight()) / 2;
        setLocation(offsetX, offsetY);

        //关闭退出程序
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        //大小不可改变
        setResizable(false);
    }

    public static void main(String[] args) {
        new JframeTest();
    }
}
