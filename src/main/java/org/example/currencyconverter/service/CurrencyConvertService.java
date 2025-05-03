package org.example.currencyconverter.service;
import org.example.currencyconverter.client.ApiClient;
import org.example.currencyconverter.exceptions.APIException;

public class CurrencyConvertService {
    public double getConvertCurrency(String fromCurrency, String toCurrency, double amount) throws APIException {
        return ApiClient.fetchCurrencyConvert(fromCurrency, toCurrency, amount);
    }
}

