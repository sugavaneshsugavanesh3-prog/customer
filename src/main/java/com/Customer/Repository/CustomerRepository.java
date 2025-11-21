package com.Customer.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.Customer.Entity.CustomerEntity;

public interface CustomerRepository extends JpaRepository<CustomerEntity, Integer> {
	
@Query(value="select branchname from bank.bankdetails where ifsccode=?1",nativeQuery=true)
public String getBranchname(int a);
}
