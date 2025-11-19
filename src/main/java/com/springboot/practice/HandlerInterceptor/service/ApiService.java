package com.springboot.practice.HandlerInterceptor.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class ApiService {

  public String performAction() {
    System.out.println("-----ApiService performAction() method invoked-----");
    return "Action performed successfully!";
  }
}
