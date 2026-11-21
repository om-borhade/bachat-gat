package com.ob.bachatgat.repositorys;

import com.ob.bachatgat.entitys.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UsersRepository extends JpaRepository<Users, Long> {


    Users findByUserName(String userName);
}