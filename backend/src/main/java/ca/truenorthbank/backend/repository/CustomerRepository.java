package ca.truenorthbank.backend.repository;

import ca.truenorthbank.backend.customer.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Long> {

}