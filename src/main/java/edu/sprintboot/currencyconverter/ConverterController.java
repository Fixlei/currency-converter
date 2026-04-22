package edu.sprintboot.currencyconverter;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

/**
 * ============================================================
 * Controller class (receives HTTP requests from the browser)
 * ============================================================
 *
 * What this class does: it "translates" HTTP requests from the
 * frontend into Service method calls, and then "translates" the
 * result back into JSON to send to the frontend.
 *
 * Annotations explained:
 *   @RestController  -- "I am a REST endpoint class, and my return
 *                        values will be auto-converted to JSON"
 *   @CrossOrigin     -- Allow other websites to embed our API (CORS)
 *   @GetMapping      -- "This method handles HTTP GET requests"
 *   @RequestParam    -- "Read the value from URL query parameters"
 * ============================================================
 */
@RestController
@CrossOrigin(origins = "*")  // Allow any website to call this API (simplified for learning)
public class ConverterController {

  /**
   * @Autowired means "Spring, please inject an ExchangeRateService
   * object here for me." We don't need to use `new` ourselves;
   * Spring handles the creation and injection for us.
   */
  @Autowired
  private ExchangeRateService exchangeRateService;

  /**
   * ------------------------------------------------------------
   * Endpoint 1: Currency conversion
   * ------------------------------------------------------------
   * How to access (try it directly in your browser):
   *   http://localhost:8080/api/convert?from=USD&to=CNY&amount=100
   *
   * Example JSON response:
   *   {
   *     "from": "USD",
   *     "to": "CNY",
   *     "amount": 100.0,
   *     "result": 724.5,
   *     "success": true
   *   }
   * ------------------------------------------------------------
   */
  @GetMapping("/api/convert")
  public Map<String, Object> convert(
      @RequestParam String from,
      @RequestParam String to,
      @RequestParam double amount) {

    // Prepare a Map to hold the result (Spring auto-converts it to JSON)
    Map<String, Object> response = new HashMap<>();

    try {
      // Call the business logic to perform the conversion
      double result = exchangeRateService.convert(from, to, amount);

      // Successful response
      response.put("from", from.toUpperCase());
      response.put("to", to.toUpperCase());
      response.put("amount", amount);
      response.put("result", result);
      response.put("success", true);

    } catch (Exception e) {
      // Failure response (e.g., invalid currency code)
      response.put("success", false);
      response.put("error", e.getMessage());
    }

    return response;
  }

  /**
   * ------------------------------------------------------------
   * Endpoint 2: Health check (tells you if the service is alive)
   * ------------------------------------------------------------
   * Access: http://localhost:8080/api/health
   * Returns: {"status": "ok"}
   * ------------------------------------------------------------
   */
  @GetMapping("/api/health")
  public Map<String, String> health() {
    Map<String, String> response = new HashMap<>();
    response.put("status", "ok");
    return response;
  }
}