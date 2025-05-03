package org.example.currencyconverter.client;

import java.io.IOException;
import org.apache.hc.client5.http.classic.methods.HttpGet;
import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;
import org.apache.hc.client5.http.impl.classic.HttpClients;
import org.apache.hc.core5.http.io.entity.EntityUtils;
import org.apache.hc.core5.http.HttpEntity;
import org.apache.hc.core5.http.io.HttpClientResponseHandler;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.currencyconverter.exceptions.APIException;
import io.github.cdimascio.dotenv.Dotenv;

public class ApiClient {
    private static final Dotenv dotenv = Dotenv.load();
    private static final String API = dotenv.get("EXCHANGE_RATE_API_KEY");

    private static double fetchApi(String url, String getInfo) throws APIException {
        try {
            // Create a new ObjectMapper object for json parsing
            ObjectMapper MAPPER = new ObjectMapper();

            //API URL to fetch the currency conversion (API ENDPOINT)
            //String url = "https://v6.exchangerate-api.com/v6/" + API + "/pair/" + fromCurrency + "/" + toCurrency + "/" + amount;

            //Create a response handler to handle the response
            HttpClientResponseHandler<Double> responseHandler = response -> {

                //Get the status code of the response
                int status = response.getCode();

                //Check if the status code is between 200 and 300 for a successful response
                if (status >= 200 && status < 300) {

                    // retrieves the HTTP entity (the body/content of the response) and convert it to a string for further use (e.g., printing, parsing)
                    HttpEntity entity = response.getEntity();
                    String result =  entity != null ? EntityUtils.toString(entity) : null;

                    if(result == null){
                        //Throw an exception if the response body is empty
                        throw new APIException("Empty response from The API");
                    }

                    try{
                        //Parse the response body to a double value
                        return MAPPER.readTree(result).get(getInfo).asDouble();
                    } catch (Exception e) {
                        //Throw an exception if the response body is not in the expected format
                        throw new APIException("Error parsing JSON response", e);
                    }
                } else {

                    //Throw an exception if the response status is not between 200 and 300
                    throw new APIException("Unexpected response status: " + status);
                }
            };

            //Create a new CloseableHttpClient object for making the request
            try(CloseableHttpClient client = HttpClients.createDefault()) {
                return client.execute(new HttpGet(url), responseHandler);
            } catch ( IOException e ) {

                //Catch any IO exception that may occur during the request
                throw new APIException("Error making request.", e);
            }
        } catch (Exception e) {

            //Catch any exception that may occur during the request
            throw new APIException("Unexpected error occurred.", e);
        }
    }

    public static double fetchCurrencyConvert(String fromCurrency, String toCurrency, double amount) throws APIException {
        try {
            String url = "https://v6.exchangerate-api.com/v6/" + API + "/pair/" + fromCurrency + "/" + toCurrency + "/" + amount;
            return fetchApi(url, "conversion_result");
        } catch (APIException e) {
            throw new APIException("Error converting currency", e);
        }
    }

    public static double fetchExchangeRate(String fromCurrency, String toCurrency) throws APIException {
        try {
            String url = "https://v6.exchangerate-api.com/v6/" + API + "/pair/" + fromCurrency + "/" + toCurrency ;
            return fetchApi(url, "conversion_rate");
        } catch (APIException e) {
            throw new APIException("Error fetching exchange rate", e);
        }
    }
}
