package com.tsubuan.rxd.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.ClientHttpRequestFactory;
import org.springframework.http.client.JdkClientHttpRequestFactory;
import org.springframework.web.client.RestClient;

@Configuration
public class RestClientConfig {
  @Bean
  public RestClient restClient() {
    return RestClient
      .builder()
      .requestFactory(this.clientHttpRequestFactory())
      .build();
  }

  @Bean
  public ClientHttpRequestFactory clientHttpRequestFactory() {
    JdkClientHttpRequestFactory factory = new JdkClientHttpRequestFactory();
    factory.enableCompression(true);
    factory.setReadTimeout(5000);
    return factory;
  }
}
