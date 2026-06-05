package jsp.springfoodorder.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jsp.springfoodorder.dto.ResponseStructure;
import jsp.springfoodorder.entity.OrderItem;
import jsp.springfoodorder.service.OrderItemService;

@RestController
@RequestMapping("/orderitems")
public class OrderItemController {

    @Autowired
    private OrderItemService service;

    // SAVE
    @PostMapping
    public ResponseEntity<ResponseStructure<OrderItem>> saveOrderItem(@RequestBody OrderItem item) {

        OrderItem saved = service.saveOrderItem(item);

        ResponseStructure<OrderItem> res = new ResponseStructure<>();
        res.setStatusCode(HttpStatus.CREATED.value());
        res.setMessage("Order item saved successfully");
        res.setData(saved);

        return new ResponseEntity<>(res, HttpStatus.CREATED);
    }

    // GET ALL
    @GetMapping
    public ResponseEntity<ResponseStructure<List<OrderItem>>> getAllOrderItems() {

        List<OrderItem> list = service.getAllOrderItems();

        ResponseStructure<List<OrderItem>> res = new ResponseStructure<>();
        res.setStatusCode(HttpStatus.OK.value());
        res.setMessage("All order items fetched");
        res.setData(list);

        return new ResponseEntity<>(res, HttpStatus.OK);
    }

    // GET BY ID
    @GetMapping("/{id}")
    public ResponseEntity<ResponseStructure<OrderItem>> getById(@PathVariable int id) {

        OrderItem item = service.getOrderItemById(id);

        ResponseStructure<OrderItem> res = new ResponseStructure<>();
        res.setStatusCode(HttpStatus.OK.value());
        res.setMessage("Order item found");
        res.setData(item);

        return new ResponseEntity<>(res, HttpStatus.OK);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseStructure<String>> delete(@PathVariable int id) {

        service.deleteOrderItem(id);

        ResponseStructure<String> res = new ResponseStructure<>();
        res.setStatusCode(HttpStatus.OK.value());
        res.setMessage("Order item deleted");
        res.setData("Deleted successfully");

        return new ResponseEntity<>(res, HttpStatus.OK);
    }
}