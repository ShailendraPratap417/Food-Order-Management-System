package jsp.springfoodorder.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jsp.springfoodorder.dto.ResponseStructure;
import jsp.springfoodorder.entity.Customer;
import jsp.springfoodorder.service.CustomerService;

@RestController
@RequestMapping("/customers")
public class CustomerController {

    @Autowired
    private CustomerService service;

    // SAVE
    @PostMapping
    public ResponseEntity<ResponseStructure<Customer>> saveCustomer(@RequestBody Customer customer) {

        Customer savedCustomer = service.saveCustomer(customer);

        ResponseStructure<Customer> res = new ResponseStructure<>();
        res.setStatusCode(HttpStatus.CREATED.value());
        res.setMessage("Customer saved successfully");
        res.setData(savedCustomer);

        return new ResponseEntity<>(res, HttpStatus.CREATED);
    }

    // GET ALL
    @GetMapping
    public ResponseEntity<ResponseStructure<List<Customer>>> getAllCustomers() {

        List<Customer> customers = service.getAllCustomers();

        ResponseStructure<List<Customer>> res = new ResponseStructure<>();
        res.setStatusCode(HttpStatus.OK.value());
        res.setMessage("All customers fetched");
        res.setData(customers);

        return new ResponseEntity<>(res, HttpStatus.OK);
    }

    // GET BY ID
    @GetMapping("/{id}")
    public ResponseEntity<ResponseStructure<Customer>> getCustomerById(@PathVariable int id) {

        Customer customer = service.getCustomerById(id);

        ResponseStructure<Customer> res = new ResponseStructure<>();
        res.setStatusCode(HttpStatus.OK.value());
        res.setMessage("Customer found");
        res.setData(customer);

        return new ResponseEntity<>(res, HttpStatus.OK);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseStructure<String>> deleteCustomer(@PathVariable int id) {

        service.deleteCustomer(id);

        ResponseStructure<String> res = new ResponseStructure<>();
        res.setStatusCode(HttpStatus.OK.value());
        res.setMessage("Customer deleted");
        res.setData("Deleted successfully");

        return new ResponseEntity<>(res, HttpStatus.OK);
    }
}