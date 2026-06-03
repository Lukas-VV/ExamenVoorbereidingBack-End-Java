package Org.Toets.Service;

import Org.Toets.Model.Sport;
import Org.Toets.Repository.SportRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SportService {

    private SportRepository sportRepository;

    @Autowired
    public SportService(SportRepository sportRepository){this.sportRepository = sportRepository;}

    public List<Sport> findAllSports(){return sportRepository.findAll();}

    public List<Sport> findAllSportByName(String sportName){
        if (sportName.isEmpty() || sportName.isBlank()) {
            throw new RuntimeException("De sport moet een naam hebben");
        } else
            return sportRepository.findSportBySportName(sportName);
    }

    public List<Sport> findFilteredSports(String name, Integer price) {
        return findAllSports().stream()
                .filter(s -> name == null || s.getSportName().equalsIgnoreCase(name))
                .filter(s -> price == null || s.getSportPrice() == price)
                .toList();
    }

    public List<Sport> findSportByPrice(int sportPrice){
        if(sportPrice <= 0)
            throw new RuntimeException("Moet geld kosten");
        else
            return sportRepository.findSportBySportPrice(sportPrice);
    }

    public Sport updateSport(String sportName,Sport newInformation){
        Sport sport = sportRepository.findSportBySportName(sportName)
                .stream()
                .findFirst().orElseThrow(()-> new RuntimeException("Sport niet gevonden"));
        sport.setSportName(newInformation.getSportName());
        sport.setSportPrice(newInformation.getSportPrice());

        return sportRepository.save(sport);

    }


}
