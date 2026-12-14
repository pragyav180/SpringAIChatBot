package com.spring.ai.demo.demo.service;

import com.spring.ai.demo.demo.entity.FormatResponse;
import reactor.core.publisher.Flux;

import java.util.List;

public interface ChatService {
    public String chat(String query,String conversationId);

   public String chatTemplate(String query);

    Flux<String> chatStream(String question);

    void save(List<String> list);
}
