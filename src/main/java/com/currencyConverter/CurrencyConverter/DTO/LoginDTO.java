package com.currencyConverter.CurrencyConverter.DTO;

import jakarta.validation.constraints.Email;
import lombok.Data;

@Data
public class LoginDTO {

    private String userPassword;
    @Email
    private String userEmail;
}
