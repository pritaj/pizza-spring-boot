package nje.hu.pizza.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

@Entity
@Table(name = "kapcsolat")
public class Kapcsolat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @NotBlank(message = "A név megadása kötelező!")
    @Size(min = 2, max = 100, message = "A név 2-100 karakter legyen!")
    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @NotBlank(message = "Az email megadása kötelező!")
    @Email(message = "Érvénytelen email formátum!")
    @Column(name = "email", nullable = false, length = 100)
    private String email;

    @Size(max = 200, message = "A tárgy maximum 200 karakter lehet!")
    @Column(name = "subject", length = 200)
    private String subject;

    @NotBlank(message = "Az üzenet megadása kötelező!")
    @Size(min = 10, max = 2000, message = "Az üzenet 10-2000 karakter legyen!")
    @Column(name = "message", nullable = false, columnDefinition = "TEXT")
    private String message;

    @Column(name = "sent_at")
    private LocalDateTime sentAt;

    // Constructorok
    public Kapcsolat() {
        this.sentAt = LocalDateTime.now();
    }

    public Kapcsolat(String name, String email, String subject, String message) {
        this.name = name;
        this.email = email;
        this.subject = subject;
        this.message = message;
        this.sentAt = LocalDateTime.now();
    }

    // Getterek és Setterek
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public LocalDateTime getSentAt() {
        return sentAt;
    }

    public void setSentAt(LocalDateTime sentAt) {
        this.sentAt = sentAt;
    }
}