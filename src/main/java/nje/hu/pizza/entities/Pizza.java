package nje.hu.pizza.entities;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;


@Entity
@Table(name = "pizza")
@Data
public class Pizza {
    @Id
    @Column(name = "nev", length = 100)
    private String nev;

    @Column(name = "kategorianev", length = 50)
    private String kategorianev;

    @Column(name = "vegetarianus")
    private Boolean vegetarianus;

    public Pizza() {
    }

    public Pizza(String nev, String kategorianev, Boolean vegetarianus) {
        this.nev = nev;
        this.kategorianev = kategorianev;
        this.vegetarianus = vegetarianus;
    }

    public String getNev() {
        return nev;
    }

    public void setNev(String nev) {
        this.nev = nev;
    }

    public String getKategorianev() {
        return kategorianev;
    }

    public void setKategorianev(String kategorianev) {
        this.kategorianev = kategorianev;
    }

    public Boolean getVegetarianus() {
        return vegetarianus;
    }

    public void setVegetarianus(Boolean vegetarianus) {
        this.vegetarianus = vegetarianus;
    }


}