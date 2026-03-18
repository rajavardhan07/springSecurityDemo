package org.hartford.springsecuritydemo.dao;

import org.hartford.springsecuritydemo.model.myUser;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<myUser, Long> {

    myUser findByName(String name);
}
