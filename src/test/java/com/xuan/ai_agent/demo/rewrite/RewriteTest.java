package com.xuan.ai_agent.demo.rewrite;

import jakarta.annotation.Resource;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.ai.rag.Query;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;
@SpringBootTest
class RewriteTest {

    @Resource
    private Rewrite rewrite;
    @Test
    void expand() {
        Query expand = rewrite.expand(new Query("啥是程序员鱼皮啊啊啊啊？"));
        Assertions.assertNotNull(expand);
    }
}