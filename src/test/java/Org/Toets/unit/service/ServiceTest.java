package Org.Toets.unit.service;

import Org.Toets.Model.Sport;
import Org.Toets.Repository.SportRepository;
import Org.Toets.Service.SportService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;

public class ServiceTest {

    @Test
    public void givenFindSportByPrice_whenSportExists_thenItIsReturned() {
        SportRepository repository = new SportRepositoryStub();
        SportService service = new SportService(repository);

        List<Sport> foundSports = service.findSportByPrice(150);

        // controleer hoeveel sporten er gevonden zijn
        Assertions.assertEquals(1, foundSports.size());

        // controleer of de prijs correct is
        Assertions.assertEquals(150, foundSports.get(0).getSportPrice());
    }
}
