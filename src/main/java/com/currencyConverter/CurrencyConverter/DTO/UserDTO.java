package com.currencyConverter.CurrencyConverter.DTO;

import jakarta.validation.constraints.Email;
import lombok.Data;

@Data
public class UserDTO {
    private Long userId;

    private String userFullName;

    @Email
    private String userEmail;
}
