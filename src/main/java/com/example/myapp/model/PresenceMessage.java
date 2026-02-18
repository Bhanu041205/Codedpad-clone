package com.example.myapp.model;

import java.time.Instant;
import java.util.List;

public class PresenceMessage {
	private String padId;
	private String userId;
	private String userName;
	private String type;
	private Instant ts;
	private List<PresenceUser> users;

	public String getPadId() {
		return padId;
	}

	public void setPadId(String padId) {
		this.padId = padId;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public Instant getTs() {
		return ts;
	}

	public void setTs(Instant ts) {
		this.ts = ts;
	}

	public List<PresenceUser> getUsers() {
		return users;
	}

	public void setUsers(List<PresenceUser> users) {
		this.users = users;
	}
}
