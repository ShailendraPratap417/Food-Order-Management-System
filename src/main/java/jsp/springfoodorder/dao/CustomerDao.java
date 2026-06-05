package jsp.springfoodorder.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import jsp.springfoodorder.entity.Customer;
import jsp.springfoodorder.repository.CustomerRepository;

@Repository
public class CustomerDao {

    @Autowired
    private CustomerRepository repository;

    public Customer saveCustomer(Customer customer) {
        return repository.save(customer);
    }

    public List<Customer> getAllCustomers() {
        return repository.findAll();
    }

    public Optional<Customer> getCustomerById(int id) {
        return repository.findById(id);
    }

    public void deleteCustomer(int id) {
        repository.deleteById(id);
    }
}