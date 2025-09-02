package com.xuan.ai_agent.demo.invoke;

import jakarta.annotation.Resource;
import org.springframework.ai.chat.messages.AssistantMessage;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

// 取消注释即可在 SpringBoot 项目启动时执行
@Component
public class SpringAiAiInvoke {

    // 注入dashscope 模型
    @Resource
    private ChatModel dashscopeChatModel;

    // 注入DeepSeek 模型
    @Resource
    private ChatModel ollamaChatModel;

    // implements CommandLineRunner
    /*@Override
    public void run(String... args) throws Exception {
        // 使用流式输出，实时打印生成的内容
        ollamaChatModel.stream(new Prompt("你好"))
                .subscribe(
                        chatResponse -> {
                            String content = chatResponse.getResult().getOutput().getText();
                            if (content != null && !content.isEmpty()) {
                                System.out.print(content); // 使用print而不是println，避免每次都换行
                            }
                        },
                        error -> System.err.println("Error: " + error.getMessage()),
                        () -> System.out.println("\n流式输出完成")
                );
        
        // 等待流式输出完成
        Thread.sleep(1000); // 等待1秒，确保流式输出完成
    }*/
}
