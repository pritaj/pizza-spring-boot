package nje.hu.pizza.entities;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "kapcsolat")
public class Uzenet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", nullable = false)  // ← OSZLOP NÉV
    private String nev;

    @Column(name = "email", nullable = false)
    private String email;

    @Column(name = "subject")
    private String targy;

    @Column(name = "message", nullable = false)
    private String uzenet;

    @Column(name = "sent_at")
    private LocalDateTime sentAt;

    // Constructors
    public Uzenet() {}

    // Getters és Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNev() { return nev; }
    public void setNev(String nev) { this.nev = nev; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getTargy() { return targy; }
    public void setTargy(String targy) { this.targy = targy; }

    public String getUzenet() { return uzenet; }
    public void setUzenet(String uzenet) { this.uzenet = uzenet; }

    public LocalDateTime getSentAt() { return sentAt; }
    public void setSentAt(LocalDateTime sentAt) { this.sentAt = sentAt; }
}