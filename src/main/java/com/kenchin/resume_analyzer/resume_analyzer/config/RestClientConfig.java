package com.kenchin.resume_analyzer.resume_analyzer.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.ClientHttpRequestFactory;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.client.RestClient;

@Configuration
public class RestClientConfig {

    @Bean
    public RestClient.Builder restClientBuilder() {  // UNIQUE NAME
        return RestClient.builder();
    }
    
    @Bean
    public RestClient restClient(RestClient.Builder builder) {  // UNIQUE NAME
        return builder
                .requestFactory(clientHttpRequestFactory())
                .build();
    }

    @Bean
    public ClientHttpRequestFactory clientHttpRequestFactory() {  // Make it a @Bean too
        SimpleClientHttpRequestFactory fac = new SimpleClientHttpRequestFactory();
        fac.setConnectTimeout(10_000);  // 10 seconds in ms
        fac.setReadTimeout(20_000);     // 20 seconds in ms
        return fac;
    }
}
