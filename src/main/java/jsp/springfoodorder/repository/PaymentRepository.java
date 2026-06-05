package jsp.springfoodorder.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import jsp.springfoodorder.entity.Payment;

public interface PaymentRepository extends JpaRepository<Payment, Integer> {

}
