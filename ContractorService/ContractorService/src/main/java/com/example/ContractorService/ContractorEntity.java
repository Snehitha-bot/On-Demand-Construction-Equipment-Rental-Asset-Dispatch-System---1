package com.example.ContractorService;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.GenerationType;
@Entity
public class ContractorEntity {
	

	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private int contractorId;

	    private String companyName;
	    private String email;
	    private String password;
	    private double creditRating;

	    public ContractorEntity() {
	    }

	    public int getContractorId() {
	        return contractorId;
	    }

	    public void setContractorId(int contractorId) {
	        this.contractorId = contractorId;
	    }

	    public String getCompanyName() {
	        return companyName;
	    }

	    public void setCompanyName(String companyName) {
	        this.companyName = companyName;
	    }

	    public String getEmail() {
	        return email;
	    }

	    public void setEmail(String email) {
	        this.email = email;
	    }

	    public String getPassword() {
	        return password;
	    }

	    public void setPassword(String password) {
	        this.password = password;
	    }

	    public double getCreditRating() {
	        return creditRating;
	    }

	    public void setCreditRating(double creditRating) {
	        this.creditRating = creditRating;
	    }

}
