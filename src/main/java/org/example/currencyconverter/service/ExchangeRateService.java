package org.example.currencyconverter.service;
import org.example.currencyconverter.client.ApiClient;
import org.example.currencyconverter.exceptions.APIException;

public class ExchangeRateService {
    public double getExchangeRate(String fromCurrency, String toCurrency) throws APIException {
        return ApiClient.fetchExchangeRate(fromCurrency, toCurrency);
    }
}
