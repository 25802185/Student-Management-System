package org.roadjava.Service;

import org.roadjava.entity.StudentDO;
import org.roadjava.req.StudentRequest;
import org.roadjava.res.TableDTO;

public interface StudentService {
    TableDTO retrieveStudents(StudentRequest request);

    boolean add(StudentDO studentDO);
    StudentDO getById(int selectedStuId);

    boolean update(StudentDO studentDO);

    boolean delete(int[] selectedStudentIds);

    int getStuNum(String s);
    int getStuNumS();
    void updateAvgScores();

    TableDTO tableAscOrDesc(StudentRequest request,String sortData);
}
