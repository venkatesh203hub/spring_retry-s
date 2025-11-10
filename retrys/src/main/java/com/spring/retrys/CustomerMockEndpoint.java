package com.spring.retrys;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

import com.spring.retrys.client.Api1Client;
import com.spring.retrys.model.account.AccountResponse;
import com.spring.retrys.model.customer.CustomerRequest;
import com.spring.retrys.model.customer.CustomerResponse;

@Endpoint
public class CustomerMockEndpoint {

    private static final String NAMESPACE_URI = "http://spring.retrys.com/model/customer";
    
    @Autowired
    Api1Client acc;

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "CustomerRequest")
    @ResponsePayload
    public CustomerResponse getCustomer(@RequestPayload CustomerRequest request) {
        CustomerResponse response = new CustomerResponse();
        System.out.println("Received CustomerId: " + request.getCustomerId());
        response.setCustomerName("venkatesh_" + request.getCustomerId());
        System.out.println("Seting CustomerName: " + response.getCustomerName());
        AccountResponse acres=  acc.call(response.getCustomerName());
        System.out.println("Received AccountId: " + acres.getAccountId());
        return response;
    }
    

}
