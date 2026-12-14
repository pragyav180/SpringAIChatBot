package com.spring.ai.demo.demo.controller;


import com.spring.ai.demo.demo.entity.FormatResponse;
import com.spring.ai.demo.demo.service.ChatService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RestController
@RequestMapping("/")
public class ChatController {

   ChatService chatService;
//    ChatClient openAIChatClient;
//    ChatClient ollamaChatClient;
//
//    public ChatController(OpenAiChatModel openAiChatModel, OllamaChatModel ollamaChatModel){
//        this.openAIChatClient = ChatClient.builder(openAiChatModel).build();
//        this.ollamaChatClient = ChatClient.builder(ollamaChatModel).build();
//    }

   ChatController(ChatService chatService){
       this.chatService = chatService;
   }

    @GetMapping("/chat")
    public ResponseEntity<String> chat(@RequestParam(value="question",required=true)String question,@RequestParam(value="id",required=true )String conversationId){


        return ResponseEntity.ok(chatService.chat(question,conversationId));

    }

    @GetMapping("/chatStream")
    public ResponseEntity<Flux<String>> chatStream(
            @RequestParam(value="question",required=true)String question){


        return ResponseEntity.ok(chatService.chatStream(question));

    }
}
