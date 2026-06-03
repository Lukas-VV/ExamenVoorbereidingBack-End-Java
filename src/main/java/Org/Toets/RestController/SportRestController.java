package Org.Toets.RestController;

import Org.Toets.Model.Sport;
import Org.Toets.Service.SportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/sports")
public class SportRestController {
    public final SportService sportService;

    @Autowired
    public SportRestController(SportService sportService){
        this.sportService = sportService;
    }

    @GetMapping
    public List<Sport> getSport(
            @RequestParam(required = false) String sportName,
            @RequestParam(required = false) Integer sportPrice
    ) {
        if (sportName != null) {
            return sportService.findAllSportByName(sportName);
        }

        if (sportPrice != null) {
            return sportService.findSportByPrice(sportPrice);
        }

        return sportService.findFilteredSports(sportName,sportPrice);
    }

    @GetMapping("name/{sportName}")
    public List<Sport> getSportByName(@PathVariable String sportName){
        return sportService.findAllSportByName(sportName);
    }

    @GetMapping("price/{sportPrice}")
    public List<Sport> getSportByPrice(@PathVariable int sportPrice){
        return sportService.findSportByPrice(sportPrice);
    }

    @PutMapping("/{sportName}")
    public Sport updateSportByName(@PathVariable String sportName,@RequestBody Sport sport){
        return sportService.updateSport(sportName,sport);

    }


}

