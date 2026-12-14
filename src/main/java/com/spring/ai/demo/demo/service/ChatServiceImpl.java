package com.spring.ai.demo.demo.service;

import com.spring.ai.demo.demo.entity.FormatResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.advisor.vectorstore.QuestionAnswerAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.document.Document;
import org.springframework.ai.rag.advisor.RetrievalAugmentationAdvisor;
import org.springframework.ai.rag.generation.augmentation.ContextualQueryAugmenter;
import org.springframework.ai.rag.retrieval.search.VectorStoreDocumentRetriever;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.core.io.Resource;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ChatServiceImpl implements ChatService{

    Logger logger = LoggerFactory.getLogger(ChatServiceImpl.class);

    ChatClient chatClient;

    @Value("classpath:/promts/system-message.st")
    private Resource systemMessage;

    @Value("classpath:/promts/user-message.st")
    private Resource userMessage;

    private VectorStore vectorStore;


    ChatServiceImpl(ChatClient chatClient,VectorStore vectorStore){
        this.chatClient = chatClient;
        this.vectorStore = vectorStore;
    }
    @Override
    public String chat(String query,String conversationId) {

//        SearchRequest searchRequest = SearchRequest.builder()
//                .topK(5)
//                .similarityThreshold(0.8)
//                .query(query)
//                .build();
//
//        List<Document> listDoc = this.vectorStore.similaritySearch(searchRequest);
//        List<String> documentList = listDoc.stream().map(item->item.getText()).collect(Collectors.toList());
//        String context = String.join(",",documentList);
//        logger.info(context);

        var advisorRag = RetrievalAugmentationAdvisor.builder().documentRetriever(
                        VectorStoreDocumentRetriever.builder()
                                .vectorStore(vectorStore)
                                .topK(5)
                                .similarityThreshold(0.5)
                                .build())
                .queryAugmenter(ContextualQueryAugmenter.builder().allowEmptyContext(true).build())
        .build();

        return this.chatClient
                .prompt()
                .user(user ->
                        user.text(this.userMessage).param("query", query))
                //.advisors(QuestionAnswerAdvisor.builder(vectorStore).searchRequest(SearchRequest.builder().topK(5).similarityThreshold(0.8).build()).build())
                .advisors(advisorRag)
                .advisors(advisor -> advisor.param(
                        ChatMemory.CONVERSATION_ID, conversationId))
                .call()
                .content();
    }

    @Override
    public String chatTemplate(String query) {
        PromptTemplate promptTemplate =
                PromptTemplate.builder()
                        .template("This is {techName} ?Tell me example of {example}").build();

        String renderMessage  = promptTemplate
                .render(Map.of("techName","SpringBoot","example","codingExample"));

        return chatClient.prompt(new Prompt(renderMessage)).system("Answer it like a java developer")
                .call().content();
    }

    @Override
    public Flux<String> chatStream(String question) {
        return  chatClient.prompt()
                .system(system ->
                        system.text(this.systemMessage))
                .user(user ->
                        user.text(this.userMessage).param("concept", question))
                .stream().content();
    }

    @Override
    public void save(List<String> list) {

       List<Document> listDoc = list.stream().map(item->new Document(item)).collect(Collectors.toList());
       this.vectorStore.add(listDoc);
    }
}
