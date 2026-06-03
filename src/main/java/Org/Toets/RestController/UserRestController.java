package Org.Toets.RestController;

import Org.Toets.Model.User;
import Org.Toets.Service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/users")
public class UserRestController {



    public UserService userService;

    @Autowired
    public UserRestController(UserService userService){
        this.userService = userService;
    }

    @GetMapping()
    public List<User> getUsers(){
        return userService.findAll();
    }

    @GetMapping("/surName/{surName}")
    public List<User> getUserBySurname(@PathVariable(value = "surName") String surName){
        return userService.getUserBySurName(surName);

    }
    @GetMapping("/{age}")
    public List<User> getUserByAge(@PathVariable int age){
        return userService.getUserByAge(age);
    }

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler({RuntimeException.class})
    public Map<String, String> handleRuntimeException(RuntimeException ex) {
        Map<String, String> errors = new HashMap<>();
        errors.put("error", ex.getMessage());
        return errors;
    }
}
