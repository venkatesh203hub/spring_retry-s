package com.spring.retrys.model.customer;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

@XmlRootElement(name = "CustomerRequest")
@XmlAccessorType(XmlAccessType.FIELD) 
@XmlType(name = "customerRequest", propOrder = {"customerId"})
public class CustomerRequest {
	
	@XmlElement(required = true)
	private String customerId;

	public String getCustomerId() {
		return customerId;
	}

	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}

}
