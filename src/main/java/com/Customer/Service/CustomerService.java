package com.Customer.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Customer.Dao.CustomerDao;
import com.Customer.Entity.CustomerEntity;

@Service
public class CustomerService {
@Autowired
CustomerDao cd;

public String postcust (List <CustomerEntity> e){
	return cd.postcust(e);
}
public List<CustomerEntity>getcust(){
	return cd.getcust();
}
public String postall(List<CustomerEntity>a) {
	return cd.postAll(a);
}
}
