package com.currencyConverter.CurrencyConverter.Sevices;

import com.currencyConverter.CurrencyConverter.DTO.LoginDTO;
import com.currencyConverter.CurrencyConverter.DTO.UserDTO;
import com.currencyConverter.CurrencyConverter.Entities.UserEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {
    private JwtService jwtService;
    private AuthenticationManager authenticationManager;

    public AuthService(JwtService jwtService,AuthenticationManager authenticationManager){
        this.jwtService = jwtService;
        this.authenticationManager = authenticationManager;
    }

    public String login(LoginDTO loginDTO) {
        Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(loginDTO.getUserEmail(),loginDTO.getUserPassword()));
        UserEntity user = (UserEntity) authentication.getPrincipal();
        return jwtService.generateToken(user);
    }
}
