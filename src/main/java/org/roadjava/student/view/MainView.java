package org.roadjava.student.view;

import org.roadjava.Service.StudentService;
import org.roadjava.Service.impl.StudentServiceImpl;
import org.roadjava.handler.MainViewHandler;
import org.roadjava.req.StudentRequest;
import org.roadjava.res.TableDTO;
import org.roadjava.student.view.ext.MainViewTable;
import org.roadjava.student.view.ext.MainViewTableModel;

import javax.swing.*;
import java.awt.*;
import java.net.URL;

public class MainView extends JFrame{
    JPanel northPanel = new JPanel();
    JButton addBtn = new JButton("添加");
    JButton updateBtn = new JButton("修改");
    JButton delBtn = new JButton("删除");
    JTextField searchText = new JTextField(15);
    JButton searchBtn = new JButton("查询/刷新");
    JButton statisticsBtn = new JButton("统计信息");
    JButton ascBtn = new JButton("升序排序");
    JButton descBtn = new JButton("降序排序");

    JPanel southPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
    JButton preBtn = new JButton("上一页");
    JButton nextBtn = new JButton("下一页");

    MainViewTable mainViewTable = new MainViewTable();

    private int pageNow = 1;
    private final int pageSize = 25;
    MainViewHandler mainViewHandler;
    private String sortStatus = null; // 排序状态：null(默认排序), asc(升序), desc(降序)
    public MainView(){
        super("学生管理系统");
        URL resource = LoginView.class.getClassLoader().getResource("小新1.png");
        Image image = new ImageIcon(resource).getImage();
        setIconImage(image);
        mainViewHandler = new MainViewHandler(this);
        Container contentPane = getContentPane();
        layoutNorth(contentPane);
        layoutSouth(contentPane);
        layoutCenter(contentPane);


        setSize(1000, 890);
        setVisible(true);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);
    }

    private void layoutSouth(Container contentPane) {
        //放置南边的组件
        southPanel.add(preBtn);
        southPanel.add(nextBtn);
        preBtn.addActionListener(mainViewHandler);
        nextBtn.addActionListener(mainViewHandler);
        contentPane.add(southPanel,BorderLayout.SOUTH);
    }
    //中间样式
    private void layoutCenter(Container contentPane) {
        TableDTO dto = getTableDTO();
        MainViewTableModel mainViewTableModel = MainViewTableModel.assmbleModel(dto.getData());
        mainViewTable.setModel(mainViewTableModel);
        mainViewTable.renderRule();
        JScrollPane jScrollPane = new JScrollPane(mainViewTable);
        contentPane.add(jScrollPane,BorderLayout.CENTER);
        showPreNext(dto.getTotalCount());
    }

    //显示上一页
    private void showPreNext(int totalCount){
        preBtn.setVisible(pageNow != 1);
        int pageCount = 0;
        if(totalCount % pageSize == 0){
            pageCount = totalCount / pageSize;
        }else{
            pageCount = totalCount / pageSize + 1;
        }
        nextBtn.setVisible(pageNow != pageCount);
    }

    private TableDTO getTableDTO() {
        //放置中间的组件
        StudentService studentService = new StudentServiceImpl();
        StudentRequest request = new StudentRequest();
        request.setPageNow(pageNow);
        request.setPageSize(pageSize);
        request.setSearchKey(searchText.getText().trim());
        TableDTO tableDTO = studentService.retrieveStudents(request);
        return tableDTO;
    }

    //对成绩进行排序
    public TableDTO tableSort(String sortData) {
        // 保存排序状态
        this.sortStatus = sortData;
        StudentService studentService = new StudentServiceImpl();
        StudentRequest request = new StudentRequest();
        request.setPageNow(pageNow);
        request.setPageSize(pageSize);
        request.setSearchKey(searchText.getText().trim());
        TableDTO tableDTO = studentService.tableAscOrDesc(request, sortData);
        // 直接更新表格数据
        MainViewTableModel.updateModel(tableDTO.getData());
        mainViewTable.renderRule();
        showPreNext(tableDTO.getTotalCount());
        return tableDTO;
    }

    private void layoutNorth(Container contentPane) {
        //增加事件监听
        addBtn.addActionListener(mainViewHandler);
        updateBtn.addActionListener(mainViewHandler);
        delBtn.addActionListener(mainViewHandler);
        searchBtn.addActionListener(mainViewHandler);
        statisticsBtn.addActionListener(mainViewHandler);
        ascBtn.addActionListener(mainViewHandler);
        descBtn.addActionListener(mainViewHandler);
        //放置北边的组件
        northPanel.add(addBtn);
        northPanel.add(updateBtn);
        northPanel.add(delBtn);
        northPanel.add(searchText);
        northPanel.add(searchBtn);
        northPanel.add(statisticsBtn);
        northPanel.add(ascBtn);
        northPanel.add(descBtn);
        contentPane.add(northPanel,BorderLayout.NORTH);
    }

    public static void main(String[] args) {
        new MainView();
    }

    public void setPageNow(int pageNow){
        this.sortStatus = null;
        this.pageNow = pageNow;
    }
    public int getPageNow(){
        return pageNow;
    }

    public void reloadTable(){
        TableDTO dto = getTableDTO();
        if (sortStatus != null) {
            // 如果有排序状态，则使用排序方法获取数据
            dto = tableSort(sortStatus);
        } else {
            // 否则使用默认查询方法
            dto = getTableDTO();
        }

        MainViewTableModel.updateModel(dto.getData());
        mainViewTable.renderRule();
        showPreNext(dto.getTotalCount());
    }



    public int[] getSelectedStudentIds(){
        int[] selectedRows = mainViewTable.getSelectedRows();
        int[] selectedIds = new int[selectedRows.length];
        for(int i=0;i<selectedRows.length;i++){
            int rowIndex = selectedRows[i];
            Object idObj = mainViewTable.getValueAt(rowIndex,1);
            selectedIds[i] = Integer.parseInt(idObj.toString());
        }
        return selectedIds;
    }
    //获取各等级人数
    public int[] getGrades() {
        StudentService studentService = new StudentServiceImpl();
        studentService.updateAvgScores();
        int excellent = studentService.getStuNum("avg_score >= 90");  // 优秀
        int good = studentService.getStuNum("avg_score >= 80 AND avg_score < 90");  // 良好
        int pass = studentService.getStuNum("avg_score >= 60 AND avg_score < 80");  // 及格
        int fail = studentService.getStuNum("avg_score < 60");  // 不及格
        return new int[]{excellent, good , pass, fail};
    }
    //获取总人数
    public int getStuNumS() {
        StudentService studentService = new StudentServiceImpl();
        return studentService.getStuNumS();
    }


}
