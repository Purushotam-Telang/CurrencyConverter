package com.currencyConverter.CurrencyConverter.DTO;

import lombok.Data;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@RequiredArgsConstructor
@Getter
@Setter
public class CurrencyDTO {
    private String currencyName;
    private Double currencyValue;

    public CurrencyDTO(String currencyName, Double currencyValue) {
        this.currencyName = currencyName;
        this.currencyValue = currencyValue;
    }
}
