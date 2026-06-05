package jsp.springfoodorder.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jsp.springfoodorder.dto.ResponseStructure;
import jsp.springfoodorder.entity.Payment;
import jsp.springfoodorder.service.PaymentService;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    @Autowired
    private PaymentService service;

    
    
    // SAVE
    @PostMapping
    public ResponseEntity<ResponseStructure<Payment>> savePayment(@RequestBody Payment payment) {

        Payment saved = service.savePayment(payment);

        ResponseStructure<Payment> res = new ResponseStructure<>();
        res.setStatusCode(HttpStatus.CREATED.value());

        // 🔥 Dynamic message
        if (saved.getPaymentStatus().toString().equals("SUCCESS")) {
            res.setMessage("Payment successful");
        } else if (saved.getPaymentStatus().toString().equals("FAILED")) {
            res.setMessage("Payment failed");
        } else {
            res.setMessage("Payment pending");
        }

        res.setData(saved);

        return new ResponseEntity<>(res, HttpStatus.CREATED);
    }

    // GET ALL
    @GetMapping
    public ResponseEntity<ResponseStructure<List<Payment>>> getAllPayments() {

        List<Payment> list = service.getAllPayments();

        ResponseStructure<List<Payment>> res = new ResponseStructure<>();
        res.setStatusCode(HttpStatus.OK.value());
        res.setMessage("All payments fetched");
        res.setData(list);

        return new ResponseEntity<>(res, HttpStatus.OK);
    }

    // GET BY ID
    @GetMapping("/{id}")
    public ResponseEntity<ResponseStructure<Payment>> getById(@PathVariable int id) {

        Payment payment = service.getPaymentById(id);

        ResponseStructure<Payment> res = new ResponseStructure<>();
        res.setStatusCode(HttpStatus.OK.value());
        res.setMessage("Payment found");
        res.setData(payment);

        return new ResponseEntity<>(res, HttpStatus.OK);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseStructure<String>> delete(@PathVariable int id) {

        service.deletePayment(id);

        ResponseStructure<String> res = new ResponseStructure<>();
        res.setStatusCode(HttpStatus.OK.value());
        res.setMessage("Payment deleted");
        res.setData("Deleted successfully");

        return new ResponseEntity<>(res, HttpStatus.OK);
    }
}