package org.roadjava.student.view;
import org.roadjava.handler.LoginHandler;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.net.URL;

public class LoginView extends JFrame{
    JLabel nameLabel = new JLabel("学生管理系统",JLabel.CENTER);
    SpringLayout springLayout = new SpringLayout();


    JPanel centerPanel = new JPanel(springLayout);

    JLabel userLabel = new JLabel("用户名:");
    JTextField userText = new JTextField();
    JLabel pwdLabel = new JLabel("密  码:");
    JPasswordField pwdText = new JPasswordField();
    JButton loginBtn = new JButton("登录");
    JButton resetBtn = new JButton("重置");

    SystemTray systemTray;
    TrayIcon trayIcon;
    LoginHandler loginHandler;
    public LoginView(){
        super("登录");
        loginHandler = new LoginHandler(this);
//        设置图标
        URL resource = LoginView.class.getClassLoader().getResource("小新1.png");
        Image image = new ImageIcon(resource).getImage();
        setIconImage(image);

        Container contentPane = getContentPane();
        nameLabel.setFont(new Font("华文行楷",Font.PLAIN,40));
        nameLabel.setPreferredSize(new Dimension(0,120));
        //添加部件
        Font CenterFont = new Font("楷体",Font.PLAIN,20);
        userLabel.setFont(CenterFont);
        userText.setPreferredSize(new Dimension(200,30));
        pwdLabel.setFont(CenterFont);
        pwdText.setPreferredSize(new Dimension(200,30));
        loginBtn.setFont(CenterFont);
        resetBtn.setFont(CenterFont);
        centerPanel.add(userLabel);
        centerPanel.add(userText);
        centerPanel.add(pwdLabel);
        centerPanel.add(pwdText);
        centerPanel.add(loginBtn);
        centerPanel.add(resetBtn);
        loginBtn.addActionListener(loginHandler);
        loginBtn.addKeyListener(loginHandler);
        resetBtn.addActionListener(loginHandler);
        Layout(contentPane);


        //增加系统托盘图标
        if(SystemTray.isSupported()){
            systemTray = SystemTray.getSystemTray();
            URL imageURL = LoginView.class.getClassLoader().getResource("image1.jpg");
            trayIcon = new TrayIcon(new ImageIcon(imageURL).getImage());
            trayIcon.setImageAutoSize(true);
            try{
                systemTray.add(trayIcon);
            }catch(AWTException e){
                e.printStackTrace();
            }
            this.addWindowListener(new WindowAdapter(){
                @Override
                public void windowIconified(WindowEvent e){
                    LoginView.this.dispose();
                }
            });
            trayIcon.addMouseListener(new MouseAdapter(){
                @Override
                public void mouseClicked(MouseEvent e){
                    int clickCount = e.getClickCount();
                    if(clickCount == 1){
                        LoginView.this.setExtendedState(JFrame.NORMAL);
                        LoginView.this.setVisible(true);
                    }
                }
            });
        }

        //设置login为默认按钮
        getRootPane().setDefaultButton(loginBtn);
        //基础设置
        setSize(600, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
        setLocationRelativeTo(null);
        setResizable(false);
    }

    private void Layout(Container contentPane) {
        //布局设置
        Spring childWidth = Spring.sum(Spring.sum(Spring.width(userLabel),Spring.width(userText)),Spring.constant(20));
        int offsetX = childWidth.getValue()/2;
        springLayout.putConstraint(SpringLayout.WEST,userLabel,-offsetX,SpringLayout.HORIZONTAL_CENTER,centerPanel);
        springLayout.putConstraint(SpringLayout.NORTH,userLabel,20,SpringLayout.NORTH,centerPanel);

        springLayout.putConstraint(SpringLayout.WEST,userText,20,SpringLayout.EAST,userLabel);
        springLayout.putConstraint(SpringLayout.NORTH,userText,0,SpringLayout.NORTH,userLabel);

        springLayout.putConstraint(SpringLayout.EAST,pwdLabel,0,SpringLayout.EAST,userLabel);
        springLayout.putConstraint(SpringLayout.NORTH,pwdLabel,30,SpringLayout.SOUTH,userLabel);

        springLayout.putConstraint(SpringLayout.WEST,pwdText,20,SpringLayout.EAST,pwdLabel);
        springLayout.putConstraint(SpringLayout.NORTH,pwdText,0,SpringLayout.NORTH,pwdLabel);

        springLayout.putConstraint(SpringLayout.EAST,loginBtn,30,SpringLayout.EAST,pwdLabel);
        springLayout.putConstraint(SpringLayout.NORTH,loginBtn,40,SpringLayout.SOUTH,pwdLabel);

        springLayout.putConstraint(SpringLayout.EAST,resetBtn,-30,SpringLayout.EAST,pwdText);
        springLayout.putConstraint(SpringLayout.NORTH,resetBtn,0,SpringLayout.NORTH,loginBtn);

        contentPane.add(nameLabel,BorderLayout.NORTH);
        contentPane.add(centerPanel,BorderLayout.CENTER);
    }

    public static void main(String[] args) {
        new LoginView();
    }

    public JTextField getUserText() {
        return userText;
    }

    public void setUserText(JTextField userText) {
        this.userText = userText;
    }

    public JPasswordField getPwdField() {
        return pwdText;
    }

    public void setPwdText(JPasswordField pwdText) {
        this.pwdText = pwdText;
    }
}
