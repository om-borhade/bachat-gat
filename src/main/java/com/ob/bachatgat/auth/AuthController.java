package com.ob.bachatgat.auth;

import com.ob.bachatgat.entitys.Users;
import com.ob.bachatgat.services.UsersService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthenticationManager authenticationManager;

    private final JwtService jwtService;

    private final UserDetailsService userDetailsService;

    private final UsersService usersService;


    public AuthController(AuthenticationManager authenticationManager, JwtService jwtService, UserDetailsService userDetailsService, UsersService usersService) {
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
        this.userDetailsService = userDetailsService;
        this.usersService = usersService;
    }

    @PostMapping("/login")
    public Map<String,String> login(@RequestBody RequestLogin requestLogin){

        Authentication authenticate= authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        requestLogin.getUserName(),
                        requestLogin.getPassword()
                )
        );

        UserDetails userDetails= userDetailsService.loadUserByUsername(requestLogin.getUserName());

        String token=jwtService.generateToken(userDetails);

         return Map.of("token",token);
    }

    @PostMapping("/register")
    public ResponseEntity<Users> create(@RequestBody Users users) {
        return ResponseEntity.status(HttpStatus.CREATED).body(usersService.create(users));
    }


}
