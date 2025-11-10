//package com.spring.retrys.service;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import com.spring.retrys.client.Api1Client;
//import com.spring.retrys.model.customer.CustomerResponse;
//
//@Service
//public class FlowService {
//
//    @Autowired
//    private Api1Client api1;
//
//    public void runFlow(String customerId) {
//        System.out.println("==== Starting SOAP Flow ====");
//
//        CustomerResponse c = api1.call(customerId);
//        System.out.println("Customer Name: " + c.getCustomerName());
//
//        System.out.println("==== Flow Completed ====");
//    }
//}
//
