package com.skynetix.ecartix.catalog;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
@SpringBootApplication(scanBasePackages = "com.skynetix.ecartix")
public class CatalogServiceApplication {
 public static void main(String[] args) { SpringApplication.run(CatalogServiceApplication.class, args); }
}
