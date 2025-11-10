package com.spring.retrys.model.account;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

@XmlRootElement(name = "AccountResponse")
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "AccountResponse", propOrder = {"accountId"})
public class AccountResponse {
    private String accountId;

	public String getAccountId() {
		return accountId;
	}

	public void setAccountId(String accountId) {
		this.accountId = accountId;
	}
    
    
}
