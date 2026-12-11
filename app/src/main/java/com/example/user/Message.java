package com.example.user;

public class Message {
    private String senderId;
    private String type; // "text" или "image"
    private String content; // текст или строка Base64 (картинка)
    private long timestamp;

    // Пустой конструктор ОБЯЗАТЕЛЕН для Firebase
    public Message() {
    }

    public Message(String senderId, String type, String content, long timestamp) {
        this.senderId = senderId;
        this.type = type;
        this.content = content;
        this.timestamp = timestamp;
    }

    public String getSenderId() { return senderId; }
    public String getType() { return type; }
    public String getContent() { return content; }
    public long getTimestamp() { return timestamp; }
}