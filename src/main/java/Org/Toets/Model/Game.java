package Org.Toets.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

import java.util.Objects;

@Entity
@Table(name = "Games")
public class Game {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long Id;

    @Column(name = "Game_name")
    @NotBlank(message = "Game naam moet ingevuld worden!")
    private String gameName;

    @Column(name = "Game_price")
    @Min(value = 20,message = "Goedkoopste is 20euro")
    private int gamePrice;

    @Column(name = "Pegi")
    private int gameAge;

    @Column(name = "Developers")
    @NotBlank(message = "Game makers moeten er bij")
    private String developers;

    protected Game(){}

    public Game(String gameName, int gamePrice,int gameAge,String developers){
        this.gameName = gameName;
        this.gamePrice = gamePrice;
        this.gameAge = gameAge;
        this.developers = developers;
    }

    public long getId() {
        return Id;
    }

    public String getGameName() {
        return gameName;
    }

    public int getGamePrice() {
        return gamePrice;
    }

    public int getGameAge() {
        return gameAge;
    }

    public String getDevelopers() {
        return developers;
    }

    public void setId(long id) {
        Id = id;
    }

    public void setGameName(String gameName) {
        this.gameName = gameName;
    }

    public void setGamePrice(int gamePrice) {
        this.gamePrice = gamePrice;
    }

    public void setGameAge(int gameAge) {
        this.gameAge = gameAge;
    }

    public void setDevelopers(String developers) {
        this.developers = developers;
    }

    @Override
    public String toString() {
        return "Game{" +
                "Id=" + Id +
                ", gameName='" + gameName + '\'' +
                ", gamePrice=" + gamePrice +
                ", gameAge=" + gameAge +
                ", developers='" + developers + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Game game = (Game) o;
        return Id == game.Id && gamePrice == game.gamePrice && gameAge == game.gameAge && Objects.equals(gameName, game.gameName) && Objects.equals(developers, game.developers);
    }

    @Override
    public int hashCode() {
        return Objects.hash(Id, gameName, gamePrice, gameAge, developers);
    }
}
