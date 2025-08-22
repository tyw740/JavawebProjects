package com.tyw;

import com.tyw.mapper.UserMapper;
import com.tyw.pojo.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest   // spring boot整合单元测试的注解
class SpringbootMybatisQuickstartApplicationTests {

    @Autowired  // 依赖注入
    private UserMapper userMapper;

    @Test
    public void testListUser(){
        List<User> userList = userMapper.list();
        userList.stream().forEach(user -> {
            System.out.println(user);

        });
    }

}
