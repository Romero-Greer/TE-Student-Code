package com.techelevator.quoteserver.model;

public class Quote {

	private int id;
	private String text;
	private String author;
	private int userId;
	private boolean isUserFavorite = false;

	public Quote() { }

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getText() {
		return text;
	}

	public void setText(String text) {
		this.text = text;
	}

	public String getAuthor() {
		return author;
	}

	public void setAuthor(String author) {
		this.author = author;
	}

	public int getUserId() {
		return userId;
	}

	public void setUserId(int userId) {
		this.userId = userId;
	}

	public boolean isUserFavorite() {
		return isUserFavorite;
	}

	public void setUserFavorite(boolean userFavorite) {
		isUserFavorite = userFavorite;
	}
}
