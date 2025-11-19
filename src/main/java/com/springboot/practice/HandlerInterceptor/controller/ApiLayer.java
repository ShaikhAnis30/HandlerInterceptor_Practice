package com.springboot.practice.HandlerInterceptor.controller;

import com.springboot.practice.HandlerInterceptor.service.ApiService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Slf4j
public class ApiLayer {

  private final ApiService apiService;

  public ApiLayer(ApiService apiService) {
    this.apiService = apiService;
  }

  @GetMapping("/action")
  public ResponseEntity<String> action() {
    System.out.println("-----ApiLayer action() method invoked-----");
    return ResponseEntity.ok(apiService.performAction());
  }
}
