package com.example.myapp.controller;

import com.example.myapp.model.PresenceMessage;
import com.example.myapp.service.PresenceRegistry;
import java.time.Instant;
import org.springframework.context.event.EventListener;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.messaging.SessionDisconnectEvent;

@Component
public class WebSocketEventListener {
	private final SimpMessagingTemplate messagingTemplate;
	private final PresenceRegistry presenceRegistry;

	public WebSocketEventListener(SimpMessagingTemplate messagingTemplate, PresenceRegistry presenceRegistry) {
		this.messagingTemplate = messagingTemplate;
		this.presenceRegistry = presenceRegistry;
	}

	@EventListener
	public void onDisconnect(SessionDisconnectEvent event) {
		presenceRegistry.leaveBySession(event.getSessionId()).ifPresent(result -> {
			PresenceMessage leave = new PresenceMessage();
			leave.setPadId(result.getPadId());
			leave.setUserId(result.getUser().getUserId());
			leave.setUserName(result.getUser().getUserName());
			leave.setType("LEAVE");
			leave.setTs(Instant.now());
			messagingTemplate.convertAndSend("/topic/pad/" + result.getPadId() + "/presence", leave);

			PresenceMessage snapshot = new PresenceMessage();
			snapshot.setPadId(result.getPadId());
			snapshot.setType("SNAPSHOT");
			snapshot.setUsers(result.getRemaining());
			snapshot.setTs(Instant.now());
			messagingTemplate.convertAndSend("/topic/pad/" + result.getPadId() + "/presence", snapshot);
		});
	}
}
