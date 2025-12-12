package com.thoikhoabiet.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

import java.util.Arrays;

@Configuration
public class CorsConfig {

  @Bean
  public CorsFilter corsFilter() {
    CorsConfiguration corsConfiguration = new CorsConfiguration();

    // Cho phép các origin (domain) nào có thể truy cập
    corsConfiguration.setAllowedOrigins(Arrays.asList(
        "http://localhost:4200",  // Angular dev server
        "http://localhost:3000"   // Hoặc React/Vue dev server
    ));

    // Cho phép các HTTP methods
    corsConfiguration.setAllowedMethods(Arrays.asList(
        "GET", "POST", "PUT", "DELETE", "OPTIONS", "PATCH"
    ));

    // Cho phép các headers
    corsConfiguration.setAllowedHeaders(Arrays.asList("*"));

    // Cho phép gửi credentials (cookies, authorization headers)
    corsConfiguration.setAllowCredentials(true);

    // Thời gian cache preflight request (tính bằng giây)
    corsConfiguration.setMaxAge(3600L);

    UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
    source.registerCorsConfiguration("/**", corsConfiguration);

    return new CorsFilter(source);
  }
}
