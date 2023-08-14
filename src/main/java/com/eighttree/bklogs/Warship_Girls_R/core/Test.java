package com.eighttree.bklogs.Warship_Girls_R.core;

import lombok.extern.slf4j.Slf4j;

import java.io.IOException;
import java.util.List;

/**
 * Test
 *
 * @author zhangzihang
 * @since 2023-07-28 11:13
 */
@Slf4j
public class Test {
    public static void main(String[] args) throws IOException {
        List<String> list = CoreUtils.getWords();
        log.info(list.toString());
    }
}
