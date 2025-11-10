package com.spring.retrys.client;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.retry.annotation.Backoff;
import org.springframework.retry.annotation.Recover;
import org.springframework.retry.annotation.Retryable;
import org.springframework.stereotype.Service;
import org.springframework.ws.client.core.WebServiceTemplate;

import com.spring.retrys.model.account.AccountRequest;
import com.spring.retrys.model.account.AccountResponse;

@Service
public class Api1Client {

    @Value("${soap_api1_url}")
    private String apiUrl;

    @Autowired
    private WebServiceTemplate template;

    @Retryable(maxAttempts = 10, backoff = @Backoff(delay = 2000))
    public AccountResponse call(String customerId) {
    	AccountRequest req = new AccountRequest();
        req.setCustomerName(customerId);
        return (AccountResponse) template.marshalSendAndReceive(apiUrl, req);
    }

    @Recover
    public AccountResponse recover(Exception ex, String customerId) {
        System.err.println("API1 failed after retries: " + ex.getMessage());
        return new AccountResponse();
    }
}

