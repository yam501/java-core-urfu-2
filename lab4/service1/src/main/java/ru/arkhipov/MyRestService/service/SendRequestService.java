package ru.arkhipov.MyRestService.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;
import ru.arkhipov.MyRestService.model.Request;
import ru.arkhipov.MyRestService.model.Response;

@Slf4j
@Service
public class SendRequestService {

    private final RestTemplate restTemplate;
    private final String service2Url;

    public SendRequestService(RestTemplate restTemplate, @Value("${service2.url}") String service2Url) {
        this.restTemplate = restTemplate;
        this.service2Url = service2Url;
    }

    public void send(Request request, long startTime) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("X-Request-Start-Time", String.valueOf(startTime));

        log.info("Sending request to Service 2 ({}): {}", service2Url, request);
        try {
            ResponseEntity<Response> answer = restTemplate.postForEntity(service2Url, new HttpEntity<>(request, headers), Response.class);
            log.info("Response received from Service 2: {}", answer.getBody());
        } catch (RestClientException e) {
            log.error("Failed to send request to Service 2: {}", e.getMessage());
        }
    }
}
