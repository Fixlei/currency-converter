package edu.sprintboot.currencyconverter;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

/**
 * ============================================================
 * Exchange Rate Service (core business logic)
 * ============================================================
 *
 * This class does only one thing: calculate "how much B currency
 * you get from X units of A currency".
 *
 * Why put the logic in a separate class?
 *   -- This is called the "Single Responsibility Principle".
 *      The Controller only handles requests, while the calculation
 *      logic lives here. It is easier to change later.
 *
 * The @Service annotation tells Spring Boot: "This is a service
 * class. Please create an object of it automatically and put it
 * into the container so anyone who needs it can get it."
 * This is the famous "Dependency Injection".
 * ============================================================
 */
@Service
public class ExchangeRateService {

  /**
   * RestTemplate is a tool provided by Spring used to send HTTP
   * requests (like "visiting a URL" from within Java code).
   */
  private final RestTemplate restTemplate = new RestTemplate();

  /**
   * Free exchange rate API URL.
   * This API requires no registration and no API key,
   * perfect for learning.
   * Example: https://open.er-api.com/v6/latest/USD
   * Returns all exchange rates with USD as the base.
   */
  private static final String API_URL = "https://open.er-api.com/v6/latest/";

  /**
   * ------------------------------------------------------------
   * Core method: convert currency
   * ------------------------------------------------------------
   * @param from   source currency code, e.g. "USD"
   * @param to     target currency code, e.g. "CNY"
   * @param amount amount of money, e.g. 100
   * @return the converted amount
   *
   * Example: convert("USD", "CNY", 100)
   *   -> Call API to get "1 USD = 7.24 CNY"
   *   -> Return 100 * 7.24 = 724.0
   * ------------------------------------------------------------
   */
  public double convert(String from, String to, double amount) {
    // Step 1: Build the full API URL
    // e.g., https://open.er-api.com/v6/latest/USD
    String url = API_URL + from.toUpperCase();

    // Step 2: Send HTTP request; the returned JSON is
    // automatically converted into a Map.
    // The JSON looks like:
    // {
    //   "base_code": "USD",
    //   "rates": { "CNY": 7.24, "EUR": 0.92, ... }
    // }
    @SuppressWarnings("unchecked")
    Map<String, Object> response = restTemplate.getForObject(url, Map.class);

    // Step 3: Extract the "rates" field from the response
    if (response == null || !response.containsKey("rates")) {
      throw new RuntimeException("API returned invalid data");
    }
    @SuppressWarnings("unchecked")
    Map<String, Number> rates = (Map<String, Number>) response.get("rates");

    // Step 4: Find the rate of the target currency
    Number rateNumber = rates.get(to.toUpperCase());
    if (rateNumber == null) {
      throw new RuntimeException("Unsupported currency: " + to);
    }
    double rate = rateNumber.doubleValue();

    // Step 5: Compute the result and return it
    double result = amount * rate;

    // Print a log line for debugging
    System.out.println("[Convert] " + amount + " " + from + " = " + result + " " + to
        + "  (rate " + rate + ")");

    return result;
  }
}