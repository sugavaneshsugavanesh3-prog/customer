package com.Customer.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;


import com.Customer.Entity.CustomerEntity;
import com.Customer.Service.CustomerService;


@RestController
public class CustomerController {
@Autowired
CustomerService cs;


@PostMapping(value="postcust")//
public String postcust(@RequestBody List<CustomerEntity>e) {
	return cs.postcust(e);
	
}
@GetMapping(value="getcust")//
public List<CustomerEntity>getcust(){
return cs.getcust();

}
@PostMapping(value="postall")
public String postall(@RequestBody List<CustomerEntity>a) {
	return cs.postall(a);
}
}