package com.spring.retrys;

import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

import com.spring.retrys.model.account.AccountRequest;
import com.spring.retrys.model.account.AccountResponse;

@Endpoint
public class AccountMockEndpoint {
	
	 private static final String NAMESPACE_URI = "http://spring.retrys.com/model/account";
	
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "AccountRequest")
    @ResponsePayload
    public AccountResponse getAccount(@RequestPayload AccountRequest request) {
        AccountResponse response = new AccountResponse();
        System.out.println("Received CustomerName: " + request.getCustomerName());
        response.setAccountId("1234_"+request.getCustomerName());
        return response;
    }

}
