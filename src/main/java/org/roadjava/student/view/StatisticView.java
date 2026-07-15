package org.roadjava.student.view;

import javax.swing.*;
import java.awt.*;
import java.text.DecimalFormat;

public class StatisticView extends JDialog {
    // 定义等级数组
    private final String[] grades = {"优秀", "良好", "一般", "不及格"};
    // 面板使用网格布局，每行显示一个等级的信息
    JPanel jPanel = new JPanel(new GridLayout(5, 1, 10, 20));
    public StatisticView(MainView mainView ,int[] counts, int total){
        super(mainView,"统计信息",true);
        // 设置百分比格式化
        DecimalFormat df = new DecimalFormat("0.00%");
        // 为每个等级创建显示组件
        for (int i = 0; i < grades.length; i++) {
            // 计算百分比
            double percentage = total > 0 ? (double) counts[i] / total : 0;
            // 创建文本标签
            JLabel label = new JLabel(String.format(
                    "%s: %s （%d人）",
                    grades[i],
                    df.format(percentage),
                    counts[i]
            ));
            // 设置字体和对齐方式
            label.setFont(new Font("SimHei", Font.PLAIN, 16));
            label.setHorizontalAlignment(SwingConstants.CENTER);
            jPanel.add(label);
        }
        // 添加边距
        jPanel.setBorder(BorderFactory.createEmptyBorder(30, 20, 30, 20));
        Container contentPane = getContentPane();
        contentPane.add(jPanel);

        setSize(400,360);
        setLocationRelativeTo(null);
        setVisible(true);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setResizable(false);
    }

}
