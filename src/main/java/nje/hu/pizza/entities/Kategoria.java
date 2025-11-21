package nje.hu.pizza.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "kategoria")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Kategoria {

    @Id
    @Column(name = "nev", length = 50)
    private String nev;

    @Column(name = "ar")
    private Integer ar;

    public String getNev() {
        return nev;
    }

    public void setNev(String nev) {
        this.nev = nev;
    }

    public Integer getAr() {
        return ar;
    }

    public void setAr(Integer ar) {
        this.ar = ar;
    }

}
