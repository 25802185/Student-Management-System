package com.roadjava.student;
import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableColumn;
import java.awt.*;
import java.util.Vector;

public class JtableDemo extends JFrame{
    public JtableDemo(){
        super("测试表格");

        Vector<Vector<Object>> data = new Vector<>();
        Vector<Object> rowVector1 = new Vector<>();
        rowVector1.addElement("1001");
        rowVector1.addElement("张三");
        rowVector1.addElement("一班");
        rowVector1.addElement(90);
        rowVector1.addElement(85);
        rowVector1.addElement(88);
        rowVector1.addElement(92);
        rowVector1.addElement(87);
        rowVector1.addElement(95);

        Vector<Object> rowVector2 = new Vector<>();
        rowVector2.addElement("1002");
        rowVector2.addElement("张三1");
        rowVector2.addElement("2班");
        rowVector2.addElement(90);
        rowVector2.addElement(85);
        rowVector2.addElement(88);
        rowVector2.addElement(92);
        rowVector2.addElement(87);
        rowVector2.addElement(95);

        data.addElement(rowVector1);
        data.addElement(rowVector2);


        StudentTableModel studentTableModel = StudentTableModel.assmbleModel(data);
        JTable jTable = new JTable(studentTableModel);
        //设置表头
        JTableHeader tableHeader = jTable.getTableHeader();
        tableHeader.setFont(new Font("楷体",Font.PLAIN,20));
        tableHeader.setForeground(Color.RED);
        //设置表格体
        jTable.setFont(new Font(null,Font.PLAIN,14));
        jTable.setForeground(Color.black);
        jTable.setGridColor(Color.BLACK);
        jTable.setRowHeight(30);
        jTable.getSelectionModel().setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);

        //设置表格列的渲染方式
        Vector<String> columns = StudentTableModel.getColumns();
        StudentCellRender render = new StudentCellRender();
        for(int i = 0; i < columns.size();i++){
            TableColumn column = jTable.getColumn(columns.get(i));
            column.setCellRenderer(render);
            if(i==0){
                column.setPreferredWidth(50);
                column.setMaxWidth(50);
                column.setResizable(false);
            }
        }



        Container contentPane = getContentPane();
        JScrollPane jScrollPane = new JScrollPane(jTable);
        contentPane.add(jScrollPane);

        setSize(800, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
        setLocationRelativeTo(null);
    }
    public static void main(String[] args) {
        new JtableDemo();
    }
}

class StudentCellRender extends DefaultTableCellRenderer {
    //在每一行显示之前被调用
    @Override
    public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
        if(row % 2 != 0){
            setBackground(Color.CYAN);
        }else{
            setBackground(Color.WHITE);
        }
        setHorizontalAlignment(DefaultTableCellRenderer.CENTER);
        return super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
    }
}

//自定义tableModel
class StudentTableModel extends DefaultTableModel{
    static Vector<String> columns = new Vector<>();
    static {
        columns.addElement("学号");
        columns.addElement("姓名");
        columns.addElement("班级");
        columns.addElement("语文");
        columns.addElement("数学");
        columns.addElement("英语");
        columns.addElement("物理");
        columns.addElement("化学");
        columns.addElement("生物");
    }
    private StudentTableModel(){
        super(null,columns);
    }
    private static StudentTableModel studentTableModel = new StudentTableModel();

    public static StudentTableModel assmbleModel(Vector<Vector<Object>> data){
        studentTableModel.setDataVector(data,columns);
        return studentTableModel;
    }

    public static Vector<String> getColumns() {
        return columns;
    }

    @Override
    public boolean isCellEditable(int row ,int column){
        return false;
    }
}