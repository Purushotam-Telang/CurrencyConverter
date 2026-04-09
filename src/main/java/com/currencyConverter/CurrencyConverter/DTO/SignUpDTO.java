package com.currencyConverter.CurrencyConverter.DTO;

import jakarta.validation.constraints.Email;
import lombok.Data;

@Data
public class SignUpDTO {

    private String userPassword;

    private String userFullName;
    @Email
    private String userEmail;
}
