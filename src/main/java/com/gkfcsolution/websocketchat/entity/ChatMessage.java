package com.gkfcsolution.websocketchat.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Created on 2025 at 12:14
 * File: ChatMessage.java.java
 * Project: websocket-chat
 *
 * @author Frank GUEKENG
 * @date 06/11/2025
 * @time 12:14
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ChatMessage {
    private Long id;
    private String sender;
    private String content;
}
