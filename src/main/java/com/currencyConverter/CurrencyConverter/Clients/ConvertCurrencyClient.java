package com.currencyConverter.CurrencyConverter.Clients;

import com.currencyConverter.CurrencyConverter.DTO.CurrencyDTO;

import java.util.List;

public interface ConvertCurrencyClient {
    public String convertCurrecny(String fromCurrency, String toCurrency, Double units);
}
