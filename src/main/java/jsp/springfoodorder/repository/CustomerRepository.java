package jsp.springfoodorder.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import jsp.springfoodorder.entity.Customer;

public interface CustomerRepository extends JpaRepository<Customer,Integer> {

}
