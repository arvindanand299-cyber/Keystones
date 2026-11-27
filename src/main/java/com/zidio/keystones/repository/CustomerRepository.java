
package com.zidio.keystones.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.zidio.keystones.entity.Customer;

@Repository
public interface CustomerRepository
        extends JpaRepository<Customer, Long> {

    boolean existsByUserEmail(String userEmail);

    boolean existsByPhone(String phone);
}
