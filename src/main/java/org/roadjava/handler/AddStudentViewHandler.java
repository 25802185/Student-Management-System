package org.roadjava.handler;

import org.roadjava.Service.StudentService;
import org.roadjava.Service.impl.StudentServiceImpl;
import org.roadjava.entity.StudentDO;
import org.roadjava.student.view.AddStudentView;
import org.roadjava.student.view.MainView;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
//录入学生数据并保存，利用StrudentServiceImpl的add函数
public class AddStudentViewHandler implements ActionListener {
    private final AddStudentView addStudentView;
    private final MainView mainView;
    public AddStudentViewHandler(AddStudentView addStudentView,MainView mainView){
        this.addStudentView = addStudentView;
        this.mainView = mainView;
    }

    @Override
    public void actionPerformed(ActionEvent e){
        JButton jButton = (JButton) e.getSource();
        String text = jButton.getText();
        if("添加".equals(text)){
            StudentService studentService = new StudentServiceImpl();
            StudentDO studentDO = addStudentView.buildStudentDO();
            boolean addResult = studentService.add(studentDO);
            if(addResult){
                //重新加载表格
                mainView.reloadTable();
                addStudentView.dispose();
            }
//            else{
//                JOptionPane.showMessageDialog(addStudentView,"添加失败,请检查输入的信息是否有误","错误",JOptionPane.ERROR_MESSAGE);
//            }
        }
    }
}
