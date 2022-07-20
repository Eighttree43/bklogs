package com.eighttree.bklogs;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * @author 八棵树
 */
@SpringBootApplication
@MapperScan({"com.baomidou.mybatisplus.samples.quickstart.mapper", "com.eighttree.bklogs.*.dao"})
public class BklogsServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(BklogsServerApplication.class, args);
    }

}
