package com.example.myapp.model;

import java.time.Instant;

public class PadResponse {
	private String id;
	private String title;
	private String language;
	private String content;
	private Instant createdAt;
	private Instant updatedAt;

	public PadResponse() {
	}

	public PadResponse(Pad pad) {
		this.id = pad.getId();
		this.title = pad.getTitle();
		this.language = pad.getLanguage();
		this.content = pad.getContent();
		this.createdAt = pad.getCreatedAt();
		this.updatedAt = pad.getUpdatedAt();
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getLanguage() {
		return language;
	}

	public void setLanguage(String language) {
		this.language = language;
	}

	public String getContent() {
		return content;
	}

	public void setContent(String content) {
		this.content = content;
	}

	public Instant getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(Instant createdAt) {
		this.createdAt = createdAt;
	}

	public Instant getUpdatedAt() {
		return updatedAt;
	}

	public void setUpdatedAt(Instant updatedAt) {
		this.updatedAt = updatedAt;
	}
}
