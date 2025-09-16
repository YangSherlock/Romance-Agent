package com.xuan.ai_agent.demo.rewrite;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.rag.Query;
import org.springframework.ai.rag.preretrieval.query.transformation.QueryTransformer;
import org.springframework.ai.rag.preretrieval.query.transformation.RewriteQueryTransformer;
import org.springframework.stereotype.Component;

@Component
public class Rewrite {

    private final ChatClient.Builder chatClientBuilder;

    public Rewrite(ChatModel dashscopeChatModel){
        chatClientBuilder = ChatClient.builder(dashscopeChatModel);
    }
    public Query expand(Query query) {

        QueryTransformer queryTransformer = RewriteQueryTransformer.builder()
                .chatClientBuilder(chatClientBuilder)
                .build();

        return queryTransformer.transform(query);

    }
}
