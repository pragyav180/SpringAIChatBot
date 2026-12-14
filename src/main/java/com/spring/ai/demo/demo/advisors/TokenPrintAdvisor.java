package com.spring.ai.demo.demo.advisors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClientRequest;
import org.springframework.ai.chat.client.ChatClientResponse;
import org.springframework.ai.chat.client.advisor.api.CallAdvisor;
import org.springframework.ai.chat.client.advisor.api.CallAdvisorChain;
import org.springframework.ai.chat.client.advisor.api.StreamAdvisor;
import org.springframework.ai.chat.client.advisor.api.StreamAdvisorChain;
import org.springframework.util.Assert;
import reactor.core.publisher.Flux;

public class TokenPrintAdvisor implements CallAdvisor, StreamAdvisor {
   Logger logger = LoggerFactory.getLogger(TokenPrintAdvisor.class);
    @Override
    public ChatClientResponse adviseCall(ChatClientRequest chatClientRequest, CallAdvisorChain callAdvisorChain) {

        this.logger.info("My token print advisor is called");
        this.logger.info("Request details>>>"+chatClientRequest.prompt().getContents());
        this.logger.info(chatClientRequest.context().values().toString());
        ChatClientResponse chatClientResponse = callAdvisorChain.nextCall(chatClientRequest);
        this.logger.info("Response received from the model");
        this.logger.info(chatClientResponse.chatResponse().toString());
        this.logger.info("Response details for usage >>>"+chatClientResponse.chatResponse().getMetadata().getUsage());
        this.logger.info("Prompt tokens >>>"+chatClientResponse.chatResponse().getMetadata().getUsage().getPromptTokens());
        this.logger.info("Completion tokens >>>"+chatClientResponse.chatResponse().getMetadata().getUsage().getCompletionTokens());
        this.logger.info("Total tokens >>>"+chatClientResponse.chatResponse().getMetadata().getUsage().getTotalTokens());
        this.logger.info("Response details for rate limit >>>"+chatClientResponse.chatResponse().getMetadata().getRateLimit());
        return chatClientResponse;
    }

    @Override
    public Flux<ChatClientResponse> adviseStream(ChatClientRequest chatClientRequest, StreamAdvisorChain streamAdvisorChain) {
        this.logger.info("My token print advisor is called");
        this.logger.info("Request details>>>"+chatClientRequest.prompt().getContents());
        this.logger.info(chatClientRequest.context().values().toString());
        Flux<ChatClientResponse> chatClientResponse = streamAdvisorChain.nextStream(chatClientRequest);

        return chatClientResponse;
    }

    @Override
    public String getName() {
        return this.getClass().getName();
    }

    @Override
    public int getOrder() {
        return 0;
    }
}
