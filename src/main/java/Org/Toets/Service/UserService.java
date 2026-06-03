package Org.Toets.Service;

import Org.Toets.Model.User;
import Org.Toets.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
public class UserService {

    private UserRepository userRepository;

    @Autowired
    public UserService(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    public List<User> findAll(){
        return userRepository.findAll();
    }

    public List<User> getUserBySurName(String surname){
        if(surname == null || surname.isBlank()){
            throw new RuntimeException("Surname moet ingevuld worden");
        }
        return userRepository.findUserBySurName(surname);

    }

    public List<User> getUserByAge(int age){
        if (age <= 0 || age >100){
            throw new RuntimeException("Kan niet een negatieve leeftijd hebben of boven 100");
        }
        return userRepository.findUserByAge(age);
    }


}
