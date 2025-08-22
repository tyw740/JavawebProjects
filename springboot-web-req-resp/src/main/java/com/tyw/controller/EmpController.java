package com.tyw.controller;

import com.tyw.pojo.Emp;
import com.tyw.pojo.Result;
import com.tyw.service.EmpService;
import com.tyw.service.impl.EmpServiceA;
import com.tyw.utils.XmlParserUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

@RestController   // 包含了两个注解：@Controller 和 @ResponseBody
public class EmpController {

    @Qualifier("empServiceA")  //  指定注入A （此注解由spring框架提供）
    @Autowired  // 代表程序在运行时，IOC容器会提供该类型的bean对象，并赋值给该变量  ---即依赖注入
    private EmpService empService;

/*    @Resource(name = "empServiceB")   指定注入B（此注解由JDK框架提供）
    private EmpService empService;*/

    @RequestMapping("/listEmp")
    public Result list(){
        // 调用service 获取数据
        List<Emp> empList = empService.listEmp();

        // 3. 响应数据
        return Result.success(empList);
    }





/*
    @RequestMapping("/listEmp")
    public Result list(){
        // 1. 加载并解析emp.xml
        String file = this.getClass().getClassLoader().getResource("emp.xml").getFile();
        System.out.println(file);
        List<Emp> empList = XmlParserUtils.parse(file, Emp.class);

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

        // 3. 响应数据
        return Result.success(empList);
    }*/
}
