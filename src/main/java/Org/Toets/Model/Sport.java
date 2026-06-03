package Org.Toets.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

import java.util.Objects;

@Entity
@Table(name = "sports")
public class Sport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "sport_name")
    @NotBlank(message = "Sport naam moet ingevuld worden")
    private String sportName;

    @Column(name = "sport_price")
    @Min(value = 100,message = "Sporten kosten meer dan 100 Euro")
    private int sportPrice;

    protected Sport(){}

    public Sport(String sportName, int sportPrice) {
        setSportName(sportName);
        setSportPrice(sportPrice);
    }

    public Long getId() {
        return id;
    }

    public String getSportName() {
        return sportName;
    }

    public int getSportPrice() {
        return sportPrice;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setSportName(String sportName) {
        this.sportName = sportName;
    }

    public void setSportPrice(int sportPrice) {
        this.sportPrice = sportPrice;
    }

    @Override
    public String toString() {
        return "Sport{" +
                "id=" + id +
                ", sportName='" + sportName + '\'' +
                ", sportPrice=" + sportPrice +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Sport sport = (Sport) o;
        return sportPrice == sport.sportPrice  && Objects.equals(sportName, sport.sportName);
    }

    @Override
    public int hashCode() {
        return Objects.hash( sportName, sportPrice);
    }
}
