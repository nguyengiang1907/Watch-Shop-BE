// controller/chatbot/ChatBotController.java
package com.example.WatchShop.controller.chatbot;

import com.example.WatchShop.model.dto.req.ChatBotReqDTO;
import com.example.WatchShop.model.dto.res.ChatBotResDTO;
import com.example.WatchShop.service.i_service.IChatBotService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("api/chatbot")
@RequiredArgsConstructor
@Slf4j
public class ChatBotController {

    private final IChatBotService chatBotService;

    @PostMapping("/send")
    public ResponseEntity<?> sendMessage(@RequestBody ChatBotReqDTO chatBotReqDTO) {
        log.info("sendMessage: {}", chatBotReqDTO.getMessage());
        String botReply = chatBotService.getResponse(chatBotReqDTO.getMessage());
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(Map.of("status", "success",
                        "data", new ChatBotResDTO(botReply, "bot")));
    }
}