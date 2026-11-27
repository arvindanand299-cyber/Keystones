package com.zidio.keystones.service;

import java.util.List;

import com.zidio.keystones.dto.CustomerDTO;

public interface CustomerService {

	public CustomerDTO createCustomer(CustomerDTO cus );

	public CustomerDTO UpdateCustomer(Long id,CustomerDTO cust);

	public CustomerDTO getCustomer(Long id);

	public List<CustomerDTO> gettAllCustomer();

	public void deleteCustomer(Long id);
}
