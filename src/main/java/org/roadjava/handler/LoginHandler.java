package org.roadjava.handler;

import org.roadjava.Service.AdminService;
import org.roadjava.Service.impl.AdminServiceImpl;
import org.roadjava.entity.AdminDO;
import org.roadjava.student.view.LoginView;
import org.roadjava.student.view.MainView;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
//用户登录验证功能
public class LoginHandler extends KeyAdapter implements ActionListener {
    private final LoginView loginView;
    public LoginHandler(LoginView loginView){
        this.loginView = loginView;
    }
    @Override
    public void actionPerformed(ActionEvent e){
        JButton jButton = (JButton) e.getSource();
        String text = jButton.getText();
        if("重置".equals(text)){
            loginView.getUserText().setText("");
            loginView.getPwdField().setText("");
        }else if("登录".equals(text)){
            login();
        }
    }

    private void login() {
        String user = loginView.getUserText().getText();
        char[] pwd = loginView.getPwdField().getPassword();
        if(user == null || user.trim().isEmpty() || pwd == null){
            JOptionPane.showMessageDialog(loginView,"用户名或密码不能为空","错误",JOptionPane.ERROR_MESSAGE);
            return;
        }
        String pwd1 = new String(pwd);
//        System.out.println("用户名:"+user+",密码:"+pwd);
        AdminService adminService = new AdminServiceImpl();
        AdminDO adminDO = new AdminDO();
        adminDO.setUsername(user);
        adminDO.setPwd(pwd1);
        boolean flag = adminService.validateAdmin(adminDO);
        if(flag){
            new MainView();
            loginView.dispose();
        }else{
            JOptionPane.showMessageDialog(loginView,"用户名或密码错误","错误",JOptionPane.ERROR_MESSAGE);
        }
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if(KeyEvent.VK_ENTER == e.getKeyCode()){
            login();
        }
    }
}
