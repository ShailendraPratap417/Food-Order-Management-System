package jsp.springfoodorder.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jsp.springfoodorder.dto.ResponseStructure;
import jsp.springfoodorder.entity.Restaurant;
import jsp.springfoodorder.service.RestaurantService;

@RestController
@RequestMapping("/restaurants")
public class RestaurantController {

    @Autowired
    private RestaurantService service;

    // SAVE
    @PostMapping
    public ResponseEntity<ResponseStructure<Restaurant>> saveRestaurant(@RequestBody Restaurant restaurant) {

    	
        Restaurant saved = service.saveRestaurant(restaurant);

        ResponseStructure<Restaurant> res = new ResponseStructure<>();
        res.setStatusCode(HttpStatus.CREATED.value());
        res.setMessage("Restaurant saved successfully");
        res.setData(saved);

        return new ResponseEntity<>(res, HttpStatus.CREATED);
    }

    // GET ALL
    @GetMapping
    public ResponseEntity<ResponseStructure<List<Restaurant>>> getAllRestaurants() {

        List<Restaurant> list = service.getAllRestaurants();

        ResponseStructure<List<Restaurant>> res = new ResponseStructure<>();
        res.setStatusCode(HttpStatus.OK.value());
        res.setMessage("All restaurants fetched");
        res.setData(list);

        return new ResponseEntity<>(res, HttpStatus.OK);
    }

    // GET BY ID
    @GetMapping("/{id}")
    public ResponseEntity<ResponseStructure<Restaurant>> getById(@PathVariable int id) {

        Restaurant restaurant = service.getRestaurantById(id);

        ResponseStructure<Restaurant> res = new ResponseStructure<>();
        res.setStatusCode(HttpStatus.OK.value());
        res.setMessage("Restaurant found");
        res.setData(restaurant);

        return new ResponseEntity<>(res, HttpStatus.OK);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseStructure<String>> delete(@PathVariable int id) {

        service.deleteRestaurant(id);

        ResponseStructure<String> res = new ResponseStructure<>();
        res.setStatusCode(HttpStatus.OK.value());
        res.setMessage("Restaurant deleted");
        res.setData("Deleted successfully");

        return new ResponseEntity<>(res, HttpStatus.OK);
    }
}