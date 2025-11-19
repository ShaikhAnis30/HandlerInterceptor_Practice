package com.springboot.practice.HandlerInterceptor.interceptor;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class InterceptorConfig implements WebMvcConfigurer {

  private final CustomInterceptor customInterceptor;

  public InterceptorConfig(CustomInterceptor customInterceptor) {
    this.customInterceptor = customInterceptor;
  }

  @Override
  public void addInterceptors(InterceptorRegistry registry) {
    System.out.println("-----InterceptorConfig addInterceptors() method invoked-----");
    registry.addInterceptor(customInterceptor)
        .addPathPatterns("/**");// Apply to all paths
    //we can configure specific to swagger paths and more
  }

}
