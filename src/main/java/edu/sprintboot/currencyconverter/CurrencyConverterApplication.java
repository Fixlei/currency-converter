package edu.sprintboot.currencyconverter;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * ============================================================
 * Program entry point (where the whole project starts)
 * ============================================================
 * <p>
 * Just like a C program has a main function, a Java Spring Boot
 * project also starts from the main method. When you run this class,
 * Spring Boot will:
 * 1. Start an embedded Tomcat server (port 8080 by default)
 * 2. Scan the whole project and find all Controllers, Services, etc.
 * 3. Wait for browsers or other programs to send requests
 *
 * @SpringBootApplication is a "magic annotation" that tells
 * Spring Boot: "This is the main program. Please start everything
 * that needs to be started."
 * ============================================================
 */
@SpringBootApplication
public class CurrencyConverterApplication {

  public static void main(String[] args) {
    SpringApplication.run(CurrencyConverterApplication.class, args);
    System.out.println("\n========================================");
    System.out.println("  Currency Converter started!");
    System.out.println("  Open your browser: http://localhost:8080");
    System.out.println("========================================\n");
  }
}