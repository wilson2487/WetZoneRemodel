package com.wetzoneremodel.remodel.service;

import com.wetzoneremodel.remodel.api.dto.ContactRequest;
import com.wetzoneremodel.remodel.exception.MailDeliveryException;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestClientResponseException;

@Service
public class ResendEmailService {

    private final RestClient resendClient;
    private final String apiKey;
    private final String from;
    private final String to;

    public ResendEmailService(
            @Value("${resend.api-key}") String apiKey,
            @Value("${resend.from}") String from,
            @Value("${resend.to}") String to) {
        this.apiKey = apiKey;
        this.from = from;
        this.to = to;
        SimpleClientHttpRequestFactory factory = new SimpleClientHttpRequestFactory();
        factory.setConnectTimeout(5000);
        factory.setReadTimeout(10000);
        this.resendClient = RestClient.builder()
                .baseUrl("https://api.resend.com")
                .requestFactory(factory)
                .defaultHeader(HttpHeaders.AUTHORIZATION, "Bearer " + apiKey)
                .defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
                .build();
    }

    public void sendInquiry(ContactRequest request) {
        if (apiKey.isBlank() || "re_example_api_key".equals(apiKey)) {
            throw new MailDeliveryException("Configure RESEND_API_KEY before sending email.");
        }

        Map<String, Object> payload = new LinkedHashMap<>();
        payload.put("from", from);
        payload.put("to", List.of(to));
        payload.put("subject", "Wetzone Remodel 網站工程詢價");
        payload.put("text", formatInquiry(request));
        if (request.email() != null && !request.email().isBlank()) {
            payload.put("reply_to", request.email().trim());
        }

        try {
            resendClient.post()
                    .uri("/emails")
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(payload)
                    .retrieve()
                    .toBodilessEntity();
        } catch (RestClientResponseException exception) {
            throw new MailDeliveryException(
                    "Resend returned HTTP " + exception.getStatusCode().value() + ".", exception);
        } catch (RestClientException exception) {
            throw new MailDeliveryException("Unable to connect to Resend.", exception);
        }
    }

    private String formatInquiry(ContactRequest request) {
        return "收到一筆網站工程詢價\n\n"
                + "姓名：" + request.name().trim() + "\n"
                + "電話：" + request.phone().trim() + "\n"
                + "Email：" + optionalValue(request.email()) + "\n"
                + "服務項目：" + request.service().trim() + "\n"
                + "施工地區：" + optionalValue(request.area()) + "\n\n"
                + "詢問內容：\n" + request.message().trim();
    }

    private String optionalValue(String value) {
        return value == null || value.isBlank() ? "未提供" : value.trim();
    }
}
