package jsp.springfoodorder.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jsp.springfoodorder.dao.CustomerDao;
import jsp.springfoodorder.entity.Customer;
import jsp.springfoodorder.exception.NoDataFoundException;

@Service
public class CustomerService {

    @Autowired
    private CustomerDao dao;

    public Customer saveCustomer(Customer customer) {
        return dao.saveCustomer(customer);
    }

    public List<Customer> getAllCustomers() {
        return dao.getAllCustomers();
    }

    public Customer getCustomerById(int id) {
        Optional<Customer> opt = dao.getCustomerById(id);

        if (opt.isPresent()) {
            return opt.get();
        } else {
            throw new NoDataFoundException("Customer not found with id " + id);
        }
    }

    public void deleteCustomer(int id) {
        dao.deleteCustomer(id);
    }
}