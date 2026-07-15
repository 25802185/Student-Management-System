package org.roadjava.handler;

import org.roadjava.Service.StudentService;
import org.roadjava.Service.impl.StudentServiceImpl;
import org.roadjava.student.view.AddStudentView;
import org.roadjava.student.view.MainView;
import org.roadjava.student.view.StatisticView;
import org.roadjava.student.view.UpdateStudentView;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MainViewHandler implements ActionListener {
    private final MainView mainView;
    public MainViewHandler(MainView mainView){
        this.mainView = mainView;
    }
    @Override
    public void actionPerformed(ActionEvent e){
        JButton jButton = (JButton)e.getSource();
        String text = jButton.getText();
        if("添加".equals(text)){
            new AddStudentView(mainView);
        }else if("修改".equals(text)){
            int[] selectedIds = mainView.getSelectedStudentIds();
            if(selectedIds.length == 0){
                JOptionPane.showMessageDialog(mainView,"请选择一个学生的信息","错误",JOptionPane.ERROR_MESSAGE);
                return;
            }else if(selectedIds.length != 1){
                JOptionPane.showMessageDialog(mainView,"一次只能修改一个学生的信息","错误",JOptionPane.ERROR_MESSAGE);
                return;
            }
            new UpdateStudentView(mainView,selectedIds[0]);
        }else if("删除".equals(text)){
            int[] selectedStudentIds = mainView.getSelectedStudentIds();
            if(selectedStudentIds.length == 0){
                JOptionPane.showMessageDialog(mainView,"请选择要删除的学生","错误",JOptionPane.ERROR_MESSAGE);
                return;
            }
            int option = JOptionPane.showConfirmDialog(mainView,"是否确认删除选中"+selectedStudentIds.length+"行学生?","确认删除",
                    JOptionPane.YES_NO_OPTION);
            if(option == javax.swing.JOptionPane.YES_OPTION){
                StudentService studentService = new StudentServiceImpl();
                boolean deleteResult = studentService.delete(selectedStudentIds);
                if(deleteResult){
                    mainView.reloadTable();
                }else{
                    JOptionPane.showMessageDialog(mainView,"删除失败","错误",JOptionPane.ERROR_MESSAGE);
                }
            }
        }else if ("查询/刷新".equals(text)){
            mainView.setPageNow(1);
            mainView.reloadTable();
        }else if("上一页".equals(text)){
            mainView.setPageNow(mainView.getPageNow()-1);
            mainView.reloadTable();
        }else if("下一页".equals(text)){
            mainView.setPageNow(mainView.getPageNow()+1);
            mainView.reloadTable();
        }else if("统计信息".equals(text)){
            int[] counts = mainView.getGrades(); // 各等级人数
            int total = mainView.getStuNumS(); // 总人数
            System.out.println("各等级人数:");
            for(int count:counts){
                System.out.print(count+"\t");
            }
            System.out.println("总人数:"+total);
            new StatisticView(mainView, counts, total);
        }else if("升序排序".equals(text)){
            mainView.tableSort("asc");
            mainView.reloadTable();
        }else if("降序排序".equals(text)) {
            mainView.tableSort("desc");
            mainView.reloadTable();
        }
    }
}
