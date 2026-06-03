package Org.Toets.Repository;

import Org.Toets.Model.Sport;
import Org.Toets.Model.User;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class DbInitializer {
    private UserRepository userRepository;
    private SportRepository sportRepository;

    @Autowired
    public DbInitializer(UserRepository userRepository,SportRepository sportRepository){
        this.userRepository = userRepository;
        this.sportRepository = sportRepository;
    }

    @PostConstruct
    public void initialize(){
        userRepository.save(new User("Lukas","Verbesselt",24));
        userRepository.save(new User("Niels","Brem",22));
        userRepository.save(new User("Chloé", "Babsa",23));
        userRepository.save(new User("Esme", "esme",23));
        userRepository.save(new User("Berm","Binici",12));
        userRepository.save(new User("Karl","Verbesselt",56));
        userRepository.save(new User("Nancy","Benne",55));


        sportRepository.save(new Sport("Voetbal",150));
        sportRepository.save(new Sport("Boxen",100));
        sportRepository.save(new Sport("ijsHockey",250));

    }

}
