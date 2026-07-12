package cn.edu.aqnu.springai_day02.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;

@RestController
@RequestMapping("/ai")
@RequiredArgsConstructor
public class ChatController {

    private final ChatClient qwenChatClient;

    @PostMapping(value = "/chat", produces = "text/plain;charset=utf-8")
   // @RequestMapping(value = "/chat", method = {RequestMethod.GET, RequestMethod.POST}, produces = "text/plain;charset=utf-8")
    public Flux<String> qwenChat(String question){

        return qwenChatClient
                .prompt()
                .user(question)
                .stream()
                .content();
    }
}
