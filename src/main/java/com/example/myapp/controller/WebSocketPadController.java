package com.example.myapp.controller;

import com.example.myapp.model.ChatMessage;
import com.example.myapp.model.PadUpdateMessage;
import com.example.myapp.model.PresenceMessage;
import com.example.myapp.model.PresenceUser;
import com.example.myapp.service.PadService;
import com.example.myapp.service.PresenceRegistry;
import java.time.Instant;
import java.util.List;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessageHeaderAccessor;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

@Controller
public class WebSocketPadController {
	private final SimpMessagingTemplate messagingTemplate;
	private final PadService padService;
	private final PresenceRegistry presenceRegistry;

	public WebSocketPadController(SimpMessagingTemplate messagingTemplate, PadService padService,
			PresenceRegistry presenceRegistry) {
		this.messagingTemplate = messagingTemplate;
		this.padService = padService;
		this.presenceRegistry = presenceRegistry;
	}

	@MessageMapping("/pad/update")
	public void updatePad(PadUpdateMessage message) {
		padService.updatePadContent(message.getPadId(), message.getTitle(), message.getLanguage(), message.getContent());
		if (message.getTs() == null) {
			message.setTs(Instant.now());
		}
		messagingTemplate.convertAndSend("/topic/pad/" + message.getPadId(), message);
	}

	@MessageMapping("/pad/chat")
	public void chat(ChatMessage message) {
		if (message.getTs() == null) {
			message.setTs(Instant.now());
		}
		messagingTemplate.convertAndSend("/topic/pad/" + message.getPadId() + "/chat", message);
	}

	@MessageMapping("/pad/join")
	public void join(PresenceMessage message, SimpMessageHeaderAccessor headerAccessor) {
		String sessionId = headerAccessor.getSessionId();
		List<PresenceUser> users = presenceRegistry.join(message.getPadId(), message.getUserId(),
				message.getUserName(), sessionId);
		PresenceMessage snapshot = new PresenceMessage();
		snapshot.setPadId(message.getPadId());
		snapshot.setType("SNAPSHOT");
		snapshot.setUsers(users);
		snapshot.setTs(Instant.now());
		messagingTemplate.convertAndSend("/topic/pad/" + message.getPadId() + "/presence", snapshot);

		PresenceMessage join = new PresenceMessage();
		join.setPadId(message.getPadId());
		join.setUserId(message.getUserId());
		join.setUserName(message.getUserName());
		join.setType("JOIN");
		join.setTs(Instant.now());
		messagingTemplate.convertAndSend("/topic/pad/" + message.getPadId() + "/presence", join);
	}
}
