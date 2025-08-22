package com.tyw.service.impl;

import com.tyw.dao.EmpDao;
import com.tyw.dao.impl.EmpDaoA;
import com.tyw.pojo.Emp;
import com.tyw.service.EmpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.List;

// @Primary  // 设定优先级（同时存在多个bean对象时）
@Service  // 将当前类交给IOC容器管理，成为IOC容器中的bean
public class EmpServiceA implements EmpService {

    @Autowired  // 代表程序在运行时，IOC容器会提供该类型的bean对象，并赋值给该变量  ---即依赖注入
    private EmpDao empDao;
    @Override
    public List<Emp> listEmp() {
        // 1. 调用dao,获取数据
        List<Emp> empList = empDao.listEmp();

        // 2. 对数据进行转换处理
        empList.stream().forEach(emp -> {
            // 对gender进行转换  1：男  2：女
            String gender = emp.getGender();
            if("1".equals(gender)){
                emp.setGender("男");
            } else if ("2".equals(gender)){
                emp.setGender("女");
            }

            // 对job进行转换  1：讲师  2：班主任  3：就业指导
            String job = emp.getJob();
            if("1".equals(job)){
                emp.setJob("讲师");
            }else if("2".equals(job)){
                emp.setJob("班主任");
            }else if("3".equals(job)){
                emp.setJob("就业指导");
            }
        });
        return empList;
    }
}
