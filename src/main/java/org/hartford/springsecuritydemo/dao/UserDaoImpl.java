package org.hartford.springsecuritydemo.dao;

import org.hartford.springsecuritydemo.model.myUser;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class UserDaoImpl{
    private List<myUser> users= new ArrayList<>();
    private PasswordEncoder pe;
    public UserDaoImpl(PasswordEncoder pe){
        this.pe = pe;
        this.users.add(new myUser("Rohit" , pe.encode("123456"),"USER"));
    }
    public myUser findByUname(String name){
        List<myUser> uList = users.stream().filter((u) -> u.getName().equals(name)).toList();
        if(uList.isEmpty())return null;
        return uList.getFirst();
    }

}
