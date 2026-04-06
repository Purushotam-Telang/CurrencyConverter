package com.currencyConverter.CurrencyConverter.Advice;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.Map;

@Getter
@Setter
@ToString
public class CurrencyAPIResponse {
    private Map<String, Double> currencies;

    public void setData(Map<String, Double> currencies) {
        this.currencies = currencies;
    }
    public Map<String, Double> getData() {
        return currencies;
    }
}
