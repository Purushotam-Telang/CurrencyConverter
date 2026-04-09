package com.currencyConverter.CurrencyConverter.Controller;

import com.currencyConverter.CurrencyConverter.DTO.LoginDTO;
import com.currencyConverter.CurrencyConverter.DTO.SignUpDTO;
import com.currencyConverter.CurrencyConverter.DTO.UserDTO;
import com.currencyConverter.CurrencyConverter.Sevices.AuthService;
import com.currencyConverter.CurrencyConverter.Sevices.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserService userService;
    private final AuthService authService;

    AuthController(UserService userService,AuthService authService){
        this.authService = authService;
        this.userService = userService;
    }

    @PostMapping("/signup")
    public ResponseEntity<UserDTO> signUp(@RequestBody SignUpDTO signUpDTO){
        UserDTO user = userService.signUp(signUpDTO);

        return ResponseEntity.ok(user);
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginDTO loginDTO){

        return ResponseEntity.ok(authService.login(loginDTO));
    }


}
