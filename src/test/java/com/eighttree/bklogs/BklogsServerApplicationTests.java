package com.eighttree.bklogs;

import com.eighttree.bklogs.common.constant.CommonConst;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class BklogsServerApplicationTests {

    @Test
    void contextLoads() {
        System.out.println("=========================== " + CommonConst.USER_AUTH_INFO);
    }

    public static void main(String[] args) {
        Integer[] s = new Integer[]{123, 456, 789};

        System.out.println();
    }

}
