
package com.zidio.keystones.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.zidio.keystones.dto.CustomerDTO;
import com.zidio.keystones.entity.Customer;
import com.zidio.keystones.repository.CustomerRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepo;

    @Override
    public CustomerDTO createCustomer(CustomerDTO cus) {

        if (customerRepo.existsByUserEmail(cus.getCustomerEmail())) {
            throw new RuntimeException("Customer email already exists");
        }

        if (customerRepo.existsByPhone(cus.getCustomerPhone())) {
            throw new RuntimeException("Customer phone already exists");
        }

        Customer customer = new Customer();

        customer.setUserEmail(cus.getCustomerEmail());
        customer.setPhone(cus.getCustomerPhone());
        customer.setAddress(cus.getAddress());
        customer.setContactPerson(cus.getContactPerson());
        customer.setActive(true);
        customer.setCreatedAt(LocalDateTime.now());

        customerRepo.save(customer);

        return mapDTO(customer);
    }

    @Override
    public CustomerDTO UpdateCustomer(Long id, CustomerDTO cust) {

        Customer customer = customerRepo.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Customer not found"));

        customer.setContactPerson(cust.getContactPerson());
        customer.setPhone(cust.getCustomerPhone());
        customer.setAddress(cust.getAddress());

        customerRepo.save(customer);

        return mapDTO(customer);
    }

    @Override
    public CustomerDTO getCustomer(Long id) {

        Customer customer = customerRepo.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Customer not found"));

        return mapDTO(customer);
    }

    @Override
    public List<CustomerDTO> gettAllCustomer() {

        return customerRepo.findAll()
                .stream()
                .map(this::mapDTO)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteCustomer(Long id) {

        Customer customer = customerRepo.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Customer not found"));

        customerRepo.delete(customer);
    }

    private CustomerDTO mapDTO(Customer customer) {

        CustomerDTO dto = new CustomerDTO();

        dto.setId(customer.getId());
        dto.setCustomerEmail(customer.getUserEmail());
        dto.setCustomerPhone(customer.getPhone());
        dto.setAddress(customer.getAddress());
        dto.setContactPerson(customer.getContactPerson());
        dto.setActive(customer.isActive());

        return dto;
    }
}
