package jsp.springfoodorder.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jsp.springfoodorder.dao.PaymentDao;
import jsp.springfoodorder.entity.Payment;
import jsp.springfoodorder.exception.NoDataFoundException;

@Service
public class PaymentService {

    @Autowired
    private PaymentDao dao;

    public Payment savePayment(Payment payment) {
        return dao.savePayment(payment);
    }

    public List<Payment> getAllPayments() {
        return dao.getAllPayments();
    }

    public Payment getPaymentById(int id) {

        Optional<Payment> opt = dao.getPaymentById(id);

        if (opt.isPresent()) {
            return opt.get();
        } else {
            throw new NoDataFoundException("Payment not found with id " + id);
        }
    }

    public void deletePayment(int id) {
        dao.deletePayment(id);
    }
}