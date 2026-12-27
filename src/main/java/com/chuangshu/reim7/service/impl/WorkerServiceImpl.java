package com.chuangshu.reim7.service.impl;

import com.chuangshu.reim7.dto.ExcelSuccessInfoDTO;
import com.chuangshu.reim7.dto.ShowWantPi;
import com.chuangshu.reim7.mapper.ReimbursementMapper;
import com.chuangshu.reim7.mapper.StudentMapper;
import com.chuangshu.reim7.mapper.WorkerMapper;
import com.chuangshu.reim7.pojo.Reimbursement;
import com.chuangshu.reim7.pojo.Student;
import com.chuangshu.reim7.pojo.Worker;
import com.chuangshu.reim7.service.WorkerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * @author Guo Jiaqi
 * @version 1.0
 * @date 2020/10/4 22:47
 */
//处理职工业务
@Service
public class WorkerServiceImpl implements WorkerService {
    @Autowired
    private ReimbursementMapper reimbursementMapper;
    @Autowired
    private StudentMapper studentMapper;
    @Autowired
    private WorkerMapper workerMapper;

    //审核成功
    @Override
    public void verifySuccess(Integer id,String reim_type, String reim_money) {
        Reimbursement reimbursement1 = new Reimbursement();
        reimbursement1.setId(id);
        List<Reimbursement> select = reimbursementMapper.select(reimbursement1);
        if (select == null || select.isEmpty()) {
            throw new IllegalStateException("未找到对应报销记录");
        }
        Reimbursement reimbursement2 = select.get(0);
        reimbursement2.setReim_type(reim_type);
        reimbursement2.setReim_money(reim_money);
        reimbursement2.setState(1);
        reimbursementMapper.updateByPrimaryKey(reimbursement2);
    }

    //审核失败
    @Override
    public void verifyFail(Integer id,String reim_type, String reim_money, String reason) {
        Reimbursement reimbursement1 = new Reimbursement();
        reimbursement1.setId(id);
        List<Reimbursement> select = reimbursementMapper.select(reimbursement1);
        if (select == null || select.isEmpty()) {
            throw new IllegalStateException("未找到对应报销记录");
        }
        Reimbursement reimbursement2 = select.get(0);
        reimbursement2.setReim_type(reim_type);
        reimbursement2.setReim_money(reim_money);
        reimbursement2.setReason(reason);
        reimbursement2.setState(2);
        reimbursementMapper.updateByPrimaryKey(reimbursement2);
    }

    private Student queryStudentByOpenId(String open_id) {
        Student student1 = new Student();
        student1.setOpen_id(open_id);
        List<Student> students = studentMapper.select(student1);
        if (students == null || students.isEmpty()) {
            throw new IllegalStateException("未找到对应学生记录");
        }
        return students.get(0);
    }

    @Override
    public List<ShowWantPi> showWantPi() {
        Integer state = 0;
        Reimbursement reimbursement1 = new Reimbursement();
        reimbursement1.setState(state);
        List<Reimbursement> reimbursements = reimbursementMapper.select(reimbursement1);
        List<ShowWantPi> list = new ArrayList<>();
        for (Reimbursement reimbursement : reimbursements) {
            Student student = queryStudentByOpenId(reimbursement.getOpen_id());
            ShowWantPi showWantPi = new ShowWantPi(reimbursement.getId(),student.getName(),student.getCollege(),student.getMyclass(),student.getSchool_num(),reimbursement.getHospital(),reimbursement.getBingli(),reimbursement.getIsHaveProve(),reimbursement.getChangeProve(),reimbursement.getMoney(),reimbursement.getBill(),reimbursement.getTime(),reimbursement.getReim_type(),reimbursement.getReim_money(),reimbursement.getReason(),reimbursement.getState());
            list.add(showWantPi);
        }
        return list;
    }

    @Override
    public List<ShowWantPi> showfail() {
        Integer state = 2;
        Reimbursement reimbursement1 = new Reimbursement();
        reimbursement1.setState(state);
        List<Reimbursement> reimbursements = reimbursementMapper.select(reimbursement1);
        List<ShowWantPi> list = new ArrayList<>();
        for (Reimbursement reimbursement : reimbursements) {
            Student student = queryStudentByOpenId(reimbursement.getOpen_id());
            ShowWantPi showWantPi = new ShowWantPi(reimbursement.getId(),student.getName(),student.getCollege(),student.getMyclass(),student.getSchool_num(),reimbursement.getHospital(),reimbursement.getBingli(),reimbursement.getIsHaveProve(),reimbursement.getChangeProve(),reimbursement.getMoney(),reimbursement.getBill(),reimbursement.getTime(),reimbursement.getReim_type(),reimbursement.getReim_money(),reimbursement.getReason(),reimbursement.getState());
            list.add(showWantPi);
        }
        return list;
    }

    @Override
    public List<ExcelSuccessInfoDTO> importSuccess() {
        Integer state = 1;
        Reimbursement reimbursement1 = new Reimbursement();
        reimbursement1.setState(state);
        List<Reimbursement> reimbursements = reimbursementMapper.select(reimbursement1);
        List<ExcelSuccessInfoDTO> list = new ArrayList<>();
        for (Reimbursement reimbursement : reimbursements) {
            Student student = queryStudentByOpenId(reimbursement.getOpen_id());
            ExcelSuccessInfoDTO excelSuccessInfoDTO = new ExcelSuccessInfoDTO(student.getName(),student.getCollege(),student.getMyclass(),student.getSchool_num(),reimbursement.getHospital(),reimbursement.getBingli(),reimbursement.getIsHaveProve(),reimbursement.getChangeProve(),reimbursement.getMoney(),reimbursement.getBill(),reimbursement.getTime(),reimbursement.getReim_type(),reimbursement.getReim_money(),reimbursement.getReason(),state);
            list.add(excelSuccessInfoDTO);
        }
        return list;
    }


    @Override
    public Worker finwor(String open_id) {
        Worker worker = new Worker();
        worker.setOpen_id(open_id);
        List<Worker> select = workerMapper.select(worker);
        if (select == null || select.isEmpty()) {
            return null;
        }
        return select.get(0);
    }
}
