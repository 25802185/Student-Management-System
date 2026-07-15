package org.roadjava.student.view;

import org.roadjava.Service.StudentService;
import org.roadjava.Service.impl.StudentServiceImpl;
import org.roadjava.entity.StudentDO;
import org.roadjava.handler.UpdateStudentViewHandler;

import javax.swing.*;
import java.awt.*;

public class UpdateStudentView extends JDialog {
    JPanel jPanel = new JPanel(new FlowLayout(FlowLayout.CENTER,10,20));
    JLabel stu_id = new JLabel("学        号:",JLabel.RIGHT);
    JTextField stu_id_field = new JTextField();
    JLabel nameLabel = new JLabel("姓        名:",JLabel.RIGHT);
    JTextField nameText = new JTextField();
    JLabel chineseLabel = new JLabel("语文成绩:",JLabel.RIGHT);
    JTextField chineseText = new JTextField();
    JLabel mathLabel = new JLabel("数学成绩:",JLabel.RIGHT);
    JTextField mathText = new JTextField();
    JLabel englishLabel = new JLabel("英语成绩:",JLabel.RIGHT);
    JTextField englishText = new JTextField();
    JLabel physicsLabel = new JLabel("物理成绩:",JLabel.RIGHT);
    JTextField physicsText = new JTextField();
    JLabel chemistryLabel = new JLabel("化学成绩:",JLabel.RIGHT);
    JTextField chemistryText = new JTextField();
    JLabel biologyLabel = new JLabel("生物成绩:",JLabel.RIGHT);
    JTextField biologyText = new JTextField();
    JButton updateBtn = new JButton("修改");

    UpdateStudentViewHandler updateStudentViewHandler;
    public UpdateStudentView(MainView mainView,int selectedId){
        super(mainView,"修改学生信息",true);
        //数据查询对应的记录并回显
        StudentService studentService = new StudentServiceImpl();
        StudentDO selectedStu = studentService.getById(selectedId);
        System.out.println(selectedId);


        updateStudentViewHandler = new UpdateStudentViewHandler(this,mainView);
        nameLabel.setPreferredSize(new Dimension(80,30));
        chineseLabel.setPreferredSize(new Dimension(80,30));
        mathLabel.setPreferredSize(new Dimension(80,30));
        englishLabel.setPreferredSize(new Dimension(80,30));
        physicsLabel.setPreferredSize(new Dimension(80,30));
        chemistryLabel.setPreferredSize(new Dimension(80,30));
        biologyLabel.setPreferredSize(new Dimension(80,30));
        stu_id.setPreferredSize(new Dimension(80,30));
        nameText.setPreferredSize(new Dimension(200,30));
        chineseText.setPreferredSize(new Dimension(200,30));
        mathText.setPreferredSize(new Dimension(200,30));
        englishText.setPreferredSize(new Dimension(200,30));
        physicsText.setPreferredSize(new Dimension(200,30));
        chemistryText.setPreferredSize(new Dimension(200,30));
        biologyText.setPreferredSize(new Dimension(200,30));
        stu_id_field.setPreferredSize(new Dimension(200,30));
        stu_id_field.setText(selectedStu.getStudent_id()+"");
        stu_id_field.setEditable(false);
        nameText.setText(selectedStu.getName());
        chineseText.setText(selectedStu.getChinese()+"");
        mathText.setText(selectedStu.getMath()+"");
        englishText.setText(selectedStu.getEnglish()+"");
        physicsText.setText(selectedStu.getPhysics()+"");
        chemistryText.setText(selectedStu.getChemistry()+"");
        biologyText.setText(selectedStu.getBiology()+"");

        jPanel.add(stu_id);
        jPanel.add(stu_id_field);
//        jPanel.add(nameLabel);
//        jPanel.add(nameText);
        jPanel.add(chineseLabel);
        jPanel.add(chineseText);
        jPanel.add(mathLabel);
        jPanel.add(mathText);
        jPanel.add(englishLabel);
        jPanel.add(englishText);
        jPanel.add(physicsLabel);
        jPanel.add(physicsText);
        jPanel.add(chemistryLabel);
        jPanel.add(chemistryText);
        jPanel.add(biologyLabel);
        jPanel.add(biologyText);
        updateBtn.addActionListener(updateStudentViewHandler);
        jPanel.add(updateBtn);
        Container contentPane = getContentPane();
        contentPane.add(jPanel);

        setSize(350,500);
        setLocationRelativeTo(null);
        setVisible(true);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setResizable(false);
    }
//    获取修改后的学生对象
    public StudentDO buildUpdateStudentDO(){
        StudentDO studentDO = new StudentDO();

        studentDO.setStudent_id(Integer.parseInt(stu_id_field.getText()));
        studentDO.setName(nameText.getText());
        studentDO.setChinese(Integer.parseInt(chineseText.getText()));
        studentDO.setMath(Integer.parseInt(mathText.getText()));
        studentDO.setEnglish(Integer.parseInt(englishText.getText()));
        studentDO.setPhysics(Integer.parseInt(physicsText.getText()));
        studentDO.setChemistry(Integer.parseInt(chemistryText.getText()));
        studentDO.setBiology(Integer.parseInt(biologyText.getText()));
        return studentDO;
    }
}
