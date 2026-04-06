package com.currencyConverter.CurrencyConverter.Controller;

import com.currencyConverter.CurrencyConverter.DTO.CurrencyDTO;
import com.currencyConverter.CurrencyConverter.Sevices.ConvertCurrencyService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
//@RequiredArgsConstructor
public class ConvertCurrencyController {

    private ConvertCurrencyService convertCurrencyService;

    public ConvertCurrencyController(ConvertCurrencyService convertCurrencyService){
        this.convertCurrencyService  = convertCurrencyService;
    }

    @GetMapping(path = "/convert")
    public String convertCurrency(@RequestParam String fromCurrency, @RequestParam String toCurrency,@RequestParam Double units){
        return convertCurrencyService.convertCurrecny(fromCurrency,toCurrency,units);
    }

}
