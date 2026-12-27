package com.chuangshu.reim7.service.impl;

import com.chuangshu.reim7.dto.MyInfoDTO;
import com.chuangshu.reim7.dto.MyReimDTO;
import com.chuangshu.reim7.mapper.ReimbursementMapper;
import com.chuangshu.reim7.mapper.StudentMapper;
import com.chuangshu.reim7.pojo.Reimbursement;
import com.chuangshu.reim7.pojo.Student;
import com.chuangshu.reim7.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * @author Guo Jiaqi
 * @version 1.0
 * @date 2020/10/4 22:46
 */
//处理学生业务
@Service
public class StudentServiceImpl implements StudentService {
    @Autowired
    private ReimbursementMapper reimbursementMapper;
    @Autowired
    private StudentMapper studentMapper;


    @Override
    public Reimbursement apply(Reimbursement reimbursement) {
        reimbursementMapper.insert(reimbursement);
        if (reimbursement.getId() == null) {
            throw new IllegalStateException("报销记录插入失败");
        }
        return reimbursementMapper.selectByPrimaryKey(reimbursement.getId());
    }

    @Override
    public MyInfoDTO myInfo(String open_id) {
        Student student1 = new Student();
        student1.setOpen_id(open_id);
        List<Student> students = studentMapper.select(student1);
        if (students == null || students.isEmpty()) {
            return null;
        }
        Student student = students.get(0);
        MyInfoDTO myInfoDTO = new MyInfoDTO(student.getName(),student.getCollege(),student.getMyclass(),student.getSchool_num());
        return myInfoDTO;
    }

    @Override
    public List<MyReimDTO> myReim(String open_id) {
        Student student1 = new Student();
        student1.setOpen_id(open_id);
        List<Student> students = studentMapper.select(student1);
        if (students == null || students.isEmpty()) {
            return null;
        }
        Student student = students.get(0);
        Reimbursement reimbursement = new Reimbursement();
        reimbursement.setOpen_id(open_id);

        List<Reimbursement> reimbursements = reimbursementMapper.select(reimbursement);

        List<MyReimDTO> list = new ArrayList<>();
        for (Reimbursement item : reimbursements) {
            MyReimDTO myReimDTO = new MyReimDTO(student.getName(),student.getCollege(),student.getMyclass(),student.getSchool_num(),item.getHospital(),item.getBingli(),item.getIsHaveProve(),item.getChangeProve(),item.getMoney(),item.getTime(),item.getBill(),item.getState(),item.getReim_type(),item.getReim_money(),item.getReason());
            list.add(myReimDTO);
        }
        return list;
    }
}
