
package com.zidio.keystones.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.zidio.keystones.dto.CustomerDTO;
import com.zidio.keystones.service.CustomerService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/customers")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService customerService;

    @PostMapping("/create")
    public ResponseEntity<CustomerDTO> createCustomer(
            @RequestBody CustomerDTO cus) {
        return ResponseEntity.ok(
                customerService.createCustomer(cus));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<CustomerDTO> updateCustomer(
            @PathVariable Long id,
            @RequestBody CustomerDTO cust) {
        return ResponseEntity.ok(
                customerService.UpdateCustomer(id, cust));
    }

    @GetMapping("/getCus/{id}")
    public ResponseEntity<CustomerDTO> getCustomer(
            @PathVariable Long id) {
        return ResponseEntity.ok(
                customerService.getCustomer(id));
    }

    @GetMapping
    public ResponseEntity<List<CustomerDTO>> getAllCustomer() {
        return ResponseEntity.ok(
                customerService.gettAllCustomer());
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteCustomer(
            @PathVariable Long id) {
        customerService.deleteCustomer(id);
        return ResponseEntity.ok("Customer deleted successfully");
    }
}
