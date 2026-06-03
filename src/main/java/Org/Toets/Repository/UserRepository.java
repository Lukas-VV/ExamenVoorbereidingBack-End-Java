package Org.Toets.Repository;


import Org.Toets.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    List<User> findUserBySurName(String surName);

    List<User> findUserByAge(int age);

//    private List<User> users;
//
//
//    public List<User> getUsers(){
//        return users;
//    }
//
//    public List<User> getUserBySurName(String surName){
//        List<User> result = new ArrayList<>();
//
//        for(User user : users){
//            if(user.getSurName().equalsIgnoreCase(surName)){
//                result.add(user);
//            }
//        }
//        return result;
//    }
//
//    public List<User> getUserByAge(int age){
//        List<User> result = new ArrayList<>();
//
//        for(User user: users){
//            if(user.getAge() == age){
//                result.add(user);
//            }
//        }
//        return result;
//    } // if(getUserByAge(age).equals(age)){
}
