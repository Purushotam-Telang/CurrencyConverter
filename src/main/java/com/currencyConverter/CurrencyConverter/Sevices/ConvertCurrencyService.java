package com.currencyConverter.CurrencyConverter.Sevices;

import com.currencyConverter.CurrencyConverter.Advice.CurrencyAPIResponse;
import com.currencyConverter.CurrencyConverter.Clients.ConvertCurrencyClient;
import com.currencyConverter.CurrencyConverter.DTO.CurrencyDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
//@RequiredArgsConstructor
public class ConvertCurrencyService implements ConvertCurrencyClient {

    private final RestClient restClient;
    public ConvertCurrencyService(RestClient restClient){
        this.restClient = restClient;
    }

    @Value(value = "${convertCurrencyService.apikey}")
    private String API_KEY;

    @Override
    public String convertCurrecny(String fromCurrency, String toCurrency, Double units) {
        try{
            CurrencyAPIResponse currencyResponse = restClient.get()
//                    .uri("?apikey={API_KEY}&currencies={toCurrency}&base_currency={fromCurrency}",API_KEY,toCurrency,fromCurrency)
                    .uri(uriBuilder -> uriBuilder
                            .queryParam("apikey", API_KEY)
                            .queryParam("currencies", toCurrency)
                            .queryParam("base_currency", fromCurrency)
                            .build())
                    .retrieve()
                    .body(CurrencyAPIResponse.class);



            Map<String, Double> map = currencyResponse.getData();

//            map.entrySet()
//                    .stream()
//                    .map(entry -> new CurrencyDTO(entry.getKey(), entry.getValue()))
//                    .toList();

            return fromCurrency +" "+units+" is "+toCurrency+" "+units* map.get(toCurrency);

        }catch (Exception e){
            System.out.println(e.getMessage());
            throw new RuntimeException(e);
        }
    }

}
