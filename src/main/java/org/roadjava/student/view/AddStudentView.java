package org.roadjava.student.view;

import org.roadjava.entity.StudentDO;
import org.roadjava.handler.AddStudentViewHandler;

import javax.swing.*;
import java.awt.*;

public class AddStudentView extends JDialog {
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
    JButton addBtn = new JButton("添加");

    AddStudentViewHandler addStudentViewHandler;
    public AddStudentView(MainView mainView){
        super(mainView,"添加学生",true);

        addStudentViewHandler = new AddStudentViewHandler(this,mainView);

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
        jPanel.add(stu_id);
        jPanel.add(stu_id_field);
        jPanel.add(nameLabel);
        jPanel.add(nameText);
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
        jPanel.add(addBtn);
        addBtn.addActionListener(addStudentViewHandler);
        Container contentPane = getContentPane();
        contentPane.add(jPanel);

        setSize(350,500);
        setLocationRelativeTo(null);
        setVisible(true);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setResizable(false);
    }
    public StudentDO buildStudentDO() {
        // 获取输入值
        String stuId = stu_id_field.getText().trim();
        String name = nameText.getText().trim();
        String chinese = chineseText.getText().trim();
        String math = mathText.getText().trim();
        String english = englishText.getText().trim();
        String physics = physicsText.getText().trim();
        String chemistry = chemistryText.getText().trim();
        String biology = biologyText.getText().trim();

        // 验证学号（纯数字）
        if (stuId.isEmpty()) {
            JOptionPane.showMessageDialog(this, "学号不能为空!", "错误", JOptionPane.ERROR_MESSAGE);
            return null;
        }else if(!stuId.matches("\\d+")){
            JOptionPane.showMessageDialog(this, "学号必须为纯数字!", "错误", JOptionPane.ERROR_MESSAGE);
            return null;
        }

        // 验证姓名
        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "姓名不能为空!", "错误", JOptionPane.ERROR_MESSAGE);
            return null;
        }

        // 验证各科成绩
        if (!validateScore(chinese, "语文")) return null;
        if (!validateScore(math, "数学")) return null;
        if (!validateScore(english, "英语")) return null;
        if (!validateScore(physics, "物理")) return null;
        if (!validateScore(chemistry, "化学")) return null;
        if (!validateScore(biology, "生物")) return null;

        StudentDO studentDO = new StudentDO();
        studentDO.setStudent_id(Integer.parseInt(stuId));
        studentDO.setName(name);
        studentDO.setChinese(Integer.parseInt(chinese));
        studentDO.setMath(Integer.parseInt(math));
        studentDO.setEnglish(Integer.parseInt(english));
        studentDO.setPhysics(Integer.parseInt(physics));
        studentDO.setChemistry(Integer.parseInt(chemistry));
        studentDO.setBiology(Integer.parseInt(biology));
        return studentDO;
    }

    private boolean validateScore(String scoreStr, String subject) {
        if (scoreStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, subject + "成绩不能为空!", "错误", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        try {
            double score = Double.parseDouble(scoreStr);
            if (score < 0 || score > 100) {
                JOptionPane.showMessageDialog(this, subject + "成绩必须在0-100之间!", "错误", JOptionPane.ERROR_MESSAGE);
                return false;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, subject + "成绩必须为数字!", "错误", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        return true;
    }
}
