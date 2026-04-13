package com.spring.ollama.sprig_ai_ollama.controllers;


import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping
public class ChatController {


   private  ChatClient ollamaChatClient;

   public ChatController(OllamaChatModel ollamaChatModel ) {
        this.ollamaChatClient = ChatClient.builder(ollamaChatModel).build();
   }

   @GetMapping("/chat")
   public ResponseEntity<String> chat(@RequestParam(value = "q", required = true) String q) {
       var resultResponse = this.ollamaChatClient
               .prompt(q)
               .call()
               .content();
       return ResponseEntity.ok(resultResponse);
    }
}
