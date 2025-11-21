package com.Customer.Dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.client.RestTemplate;

import com.Customer.Entity.CustomerEntity;
import com.Customer.Repository.CustomerRepository;

@Repository
public class CustomerDao {
@Autowired
CustomerRepository cr;
@Autowired
RestTemplate rt;
public String postcust (List <CustomerEntity>e) {//
cr.saveAll(e);
return "save all successfully";


}
public List<CustomerEntity>getcust(){//
List<CustomerEntity>e=cr.findAll();
return e;
}
@PostMapping(value="postall")
public String postAll(List<CustomerEntity>a) {
String url1="http://localhost:8080/getBranchnameFromifsccode/";// get details from ifsc codes
a.forEach(b->{
	String c=rt.exchange(url1+b.getIfscode(), HttpMethod.GET,null,String.class).getBody();
			b.setBranchname(c);
});
cr.saveAll(a);
return "posted successfully with branchname";

}
}
