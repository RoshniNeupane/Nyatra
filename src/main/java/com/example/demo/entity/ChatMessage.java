package com.example.demo.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class ChatMessage {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "accepted_client_id")
    private AcceptedClient acceptedClient;

    private String message;
    private boolean fromLawyer;
    private LocalDateTime timestamp;

    // Getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public AcceptedClient getAcceptedClient() { return acceptedClient; }
    public void setAcceptedClient(AcceptedClient acceptedClient) { this.acceptedClient = acceptedClient; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public boolean isFromLawyer() { return fromLawyer; }
    public void setFromLawyer(boolean fromLawyer) { this.fromLawyer = fromLawyer; }

    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
}
