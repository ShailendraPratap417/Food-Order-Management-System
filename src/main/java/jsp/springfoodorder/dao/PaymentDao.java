package jsp.springfoodorder.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import jsp.springfoodorder.entity.Payment;
import jsp.springfoodorder.repository.PaymentRepository;

@Repository
public class PaymentDao {

    @Autowired
    private PaymentRepository repository;

    public Payment savePayment(Payment payment) {
        return repository.save(payment);
    }

    public List<Payment> getAllPayments() {
        return repository.findAll();
    }

    public Optional<Payment> getPaymentById(int id) {
        return repository.findById(id);
    }

    public void deletePayment(int id) {
        repository.deleteById(id);
    }
}