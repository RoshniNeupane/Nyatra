package com.example.demo.entity;

import jakarta.persistence.*;

@Entity
public class AcceptedClient {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String caseType;
    private String lastMessage;
    private String timestamp;
    private int unread;
    private boolean online;

    @ManyToOne
    @JoinColumn(name = "lawyer_id")
    private Users lawyer;
    private Long requestId;

    public Long getRequestId() {
        return requestId;
    }

    public void setRequestId(Long requestId) {
        this.requestId = requestId;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCaseType() { return caseType; }
    public void setCaseType(String caseType) { this.caseType = caseType; }

    public String getLastMessage() { return lastMessage; }
    public void setLastMessage(String lastMessage) { this.lastMessage = lastMessage; }

    public String getTimestamp() { return timestamp; }
    public void setTimestamp(String timestamp) { this.timestamp = timestamp; }

    public int getUnread() { return unread; }
    public void setUnread(int unread) { this.unread = unread; }

    public boolean isOnline() { return online; }
    public void setOnline(boolean online) { this.online = online; }

    public Users getLawyer() { return lawyer; }
    public void setLawyer(Users lawyer) { this.lawyer = lawyer; }
}
