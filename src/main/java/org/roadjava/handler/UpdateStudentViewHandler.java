 package org.roadjava.handler;

 import org.roadjava.Service.StudentService;
 import org.roadjava.Service.impl.StudentServiceImpl;
 import org.roadjava.entity.StudentDO;
 import org.roadjava.student.view.MainView;
 import org.roadjava.student.view.UpdateStudentView;

 import javax.swing.*;
 import java.awt.event.ActionEvent;
 import java.awt.event.ActionListener;
//修改已存在的学生记录
public class UpdateStudentViewHandler implements ActionListener {
    private final UpdateStudentView updateStudentView;
    private final MainView mainView;
    public UpdateStudentViewHandler(UpdateStudentView updateStudentView, MainView mainView){
        this.updateStudentView = updateStudentView;
        this.mainView = mainView;
    }

    @Override
    public void actionPerformed(ActionEvent e){
        JButton jButton = (JButton) e.getSource();
        String text = jButton.getText();
        if("修改".equals(text)){
            StudentService studentService = new StudentServiceImpl();
            StudentDO studentDO = updateStudentView.buildUpdateStudentDO();
            System.out.println(studentDO);
            boolean updateResult = studentService.update(studentDO);
            if(updateResult){
                //重新加载表格
                mainView.reloadTable();
                updateStudentView.dispose();
            }else{
                JOptionPane.showMessageDialog(updateStudentView,"修改失败,请检查输入的信息是否有误","错误",JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
