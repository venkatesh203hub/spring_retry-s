package com.spring.retrys.model.account;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

@XmlRootElement(name = "AccountRequest")
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "AccountRequest", propOrder = {"customerName"})
public class AccountRequest {
	@XmlElement(required = true)
    private String customerName;

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
    
    
}

