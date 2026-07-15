package org.roadjava.student.view.ext;

import javax.swing.table.DefaultTableModel;
import java.util.Vector;

public class MainViewTableModel extends DefaultTableModel{
    static Vector<String> columns = new Vector<>();
    static {
        columns.addElement("序号");
        columns.addElement("学号");
        columns.addElement("姓名");
        columns.addElement("语文");
        columns.addElement("数学");
        columns.addElement("英语");
        columns.addElement("物理");
        columns.addElement("化学");
        columns.addElement("生物");
        columns.addElement("平均成绩");
        columns.addElement("等级");
    }
    private MainViewTableModel(){
        super(null,columns);
    }
    private static final MainViewTableModel mainViewTableModel = new MainViewTableModel();

    public static MainViewTableModel assmbleModel(Vector<Vector<Object>> data){
        mainViewTableModel.setDataVector(data,columns);
        return mainViewTableModel;
    }
    public static void updateModel(Vector<Vector<Object>> data){
        mainViewTableModel.setDataVector(data,columns);
    }
    public static Vector<String> getColumns() {
        return columns;
    }

    @Override
    public boolean isCellEditable(int row ,int column){
        return false;
    }
}
