package ca.truenorthbank.backend.service;

import java.util.Optional;
import ca.truenorthbank.backend.customer.Customer;
import ca.truenorthbank.backend.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public Customer createCustomer(Customer customer) {
        return customerRepository.save(customer);
    }


    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }
    public Optional<Customer> getCustomerById(Long id) {
        return customerRepository.findById(id);
    }
    public Optional<Customer> updateCustomer(Long id, Customer updatedCustomer) {
        Optional<Customer> customerOptional = customerRepository.findById(id);
        if (customerOptional.isPresent()) {

            Customer customer = customerOptional.get();
            customer.setFirstName(updatedCustomer.getFirstName());

            customer.setLastName(updatedCustomer.getLastName());

            customer.setEmail(updatedCustomer.getEmail());

            customer.setPhoneNumber(updatedCustomer.getPhoneNumber());// We'll write the update code here next.
            customerRepository.save(customer);

            return Optional.of(customer);

        }

        return Optional.empty();

    }
    public boolean deleteCustomer(Long id) {

        if (customerRepository.existsById(id)) {
            customerRepository.deleteById(id);
            return true;
        }

        return false;
    }
}