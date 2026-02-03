package com.bracits.payrollmybrac;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class PayrollMybracApplication {

  public static void main(String[] args) {
    SpringApplication.run(PayrollMybracApplication.class, args);
  }

  @GetMapping("/index")
  public String home() {
    return "Welcome to the Payroll MyBrac application!.";
  }
}