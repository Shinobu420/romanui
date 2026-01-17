package de.hsrm.mi.devops.romanui.config;

import de.hsrm.mi.devops.romanui.clients.CalcClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class ClientConfig {
    @Value("${spring.cloud.http.services.calcservice.url}")
    private String baseUrl;

    @Bean
    CalcClient calcClient() {
        RestClient restClient = RestClient.builder().baseUrl(baseUrl).build();
        return new CalcClient() {
            @Override
            public String listSum(String list) {
                return restClient.get()
                        .uri(uriBuilder -> uriBuilder.path("/listsum")
                                .queryParam("list", list)
                                .build()).retrieve().body(String.class);
            }
        };
    }
}