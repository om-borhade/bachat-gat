package com.ob.bachatgat.auth;

import com.ob.bachatgat.entitys.Roles;
import com.ob.bachatgat.entitys.Users;
import com.ob.bachatgat.repositorys.RolesRepository;
import com.ob.bachatgat.repositorys.UsersRepository;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {


    private UsersRepository usersRepository;

    private RolesRepository rolesRepository;

    public CustomUserDetailsService(UsersRepository usersRepository, RolesRepository rolesRepository) {
        this.usersRepository = usersRepository;
        this.rolesRepository = rolesRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        Users users =usersRepository.findByUserName(username);
        Roles role = rolesRepository.findByRoleId(users.getRoleId());
        if(users==null){
            new UsernameNotFoundException("user not found");
        }

        return User
                .withUsername(users.getUserName())
                .password(users.getPassword())
                .roles(role.getRoleName())
                .build();

    }
}
