package com.xuan.ai_agent.demo.expander;

import jakarta.annotation.Resource;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.ai.rag.Query;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
@SpringBootTest
class MultiQueryExpanderDemoTest {

    @Resource
    private MultiQueryExpanderDemo multiQueryExpanderDemo;
    @Test
    void expand() {
        List<Query> expand = multiQueryExpanderDemo.expand("程序员鱼皮是谁呀啊啊啊啊啊啊？");
        Assertions.assertNotNull(expand);
    }
}