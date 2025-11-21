package com.Customer.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table (name="Bankdetails")
public class CustomerEntity {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int id;
	private int accnumber;
	private int ifscode;
	private String branchname;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public int getAccnumber() {
		return accnumber;
	}
	public void setAccnumber(int accnumber) {
		this.accnumber = accnumber;
	}
	public int getIfscode() {
		return ifscode;
	}
	public void setIfscode(int ifscode) {
		this.ifscode = ifscode;
	}
	public String getBranchname() {
		return branchname;
	}
	public void setBranchname(String branchname) {
		this.branchname = branchname;
	}
	@Override
	public String toString() {
		return "CustomerEntity [id=" + id + ", accnumber=" + accnumber + ", ifscode=" + ifscode + ", branchname="
				+ branchname + "]";
	}
	
	
}
