package Org.Toets.Repository;


import Org.Toets.Model.User;
import Org.Toets.Service.UserService;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class UserRepository {
    private UserService userService;

    private List<User> users;

    public UserRepository(){
        users = new ArrayList<>(List.of(
           new User("Lukas","Verbesselt",24),
           new User("Chloé", "Babsa",23),
           new User("Niels","Brem",22),
           new User("Esme", "esme",23),
           new User("Berm","Binici",12),
           new User("Karl","Verbesselt",56),
           new User("Nancy","Benne",55)
        ));
    }

    public List<User> getUsers(){
        return users;
    }
}
