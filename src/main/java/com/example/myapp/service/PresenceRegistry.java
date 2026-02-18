package com.example.myapp.service;

import com.example.myapp.model.PresenceUser;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import org.springframework.stereotype.Component;

@Component
public class PresenceRegistry {
	private final ConcurrentMap<String, ConcurrentMap<String, PresenceUser>> padUsers = new ConcurrentHashMap<>();
	private final ConcurrentMap<String, SessionInfo> sessions = new ConcurrentHashMap<>();

	public List<PresenceUser> join(String padId, String userId, String userName, String sessionId) {
		ConcurrentMap<String, PresenceUser> users = padUsers.computeIfAbsent(padId, key -> new ConcurrentHashMap<>());
		users.put(userId, new PresenceUser(userId, userName));
		sessions.put(sessionId, new SessionInfo(padId, userId, userName));
		return new ArrayList<>(users.values());
	}

	public Optional<LeaveResult> leaveBySession(String sessionId) {
		SessionInfo sessionInfo = sessions.remove(sessionId);
		if (sessionInfo == null) {
			return Optional.empty();
		}
		ConcurrentMap<String, PresenceUser> users = padUsers.get(sessionInfo.padId);
		PresenceUser removed = new PresenceUser(sessionInfo.userId, sessionInfo.userName);
		if (users != null) {
			PresenceUser stored = users.remove(sessionInfo.userId);
			if (stored != null) {
				removed = stored;
			}
			if (users.isEmpty()) {
				padUsers.remove(sessionInfo.padId);
			}
		}
		List<PresenceUser> remaining = users == null ? List.of() : new ArrayList<>(users.values());
		return Optional.of(new LeaveResult(sessionInfo.padId, removed, remaining));
	}

	public static class LeaveResult {
		private final String padId;
		private final PresenceUser user;
		private final List<PresenceUser> remaining;

		public LeaveResult(String padId, PresenceUser user, List<PresenceUser> remaining) {
			this.padId = padId;
			this.user = user;
			this.remaining = remaining;
		}

		public String getPadId() {
			return padId;
		}

		public PresenceUser getUser() {
			return user;
		}

		public List<PresenceUser> getRemaining() {
			return remaining;
		}
	}

	private static class SessionInfo {
		private final String padId;
		private final String userId;
		private final String userName;

		private SessionInfo(String padId, String userId, String userName) {
			this.padId = padId;
			this.userId = userId;
			this.userName = userName;
		}
	}
}
