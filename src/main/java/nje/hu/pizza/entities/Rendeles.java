package nje.hu.pizza.entities;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "rendeles")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Rendeles {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "az")
    private Integer az;

    @Column(name = "pizzanev", length = 100)
    private String pizzanev;

    @Column(name = "darab")
    private Integer darab;

    @Column(name = "felvetel")
    private LocalDateTime felvetel;

    @Column(name = "kiszallitas")
    private LocalDateTime kiszallitas;

    public Integer getAz() {
        return az;
    }

    public void setAz(Integer az) {
        this.az = az;
    }

    public String getPizzanev() {
        return pizzanev;
    }

    public void setPizzanev(String pizzanev) {
        this.pizzanev = pizzanev;
    }

    public Integer getDarab() {
        return darab;
    }

    public void setDarab(Integer darab) {
        this.darab = darab;
    }

    public LocalDateTime getFelvetel() {
        return felvetel;
    }

    public void setFelvetel(LocalDateTime felvetel) {
        this.felvetel = felvetel;
    }

    public LocalDateTime getKiszallitas() {
        return kiszallitas;
    }

    public void setKiszallitas(LocalDateTime kiszallitas) {
        this.kiszallitas = kiszallitas;
    }
}