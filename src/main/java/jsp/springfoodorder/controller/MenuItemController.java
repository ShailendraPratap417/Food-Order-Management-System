package jsp.springfoodorder.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jsp.springfoodorder.dto.ResponseStructure;
import jsp.springfoodorder.entity.MenuItem;
import jsp.springfoodorder.service.MenuItemService;

@RestController
@RequestMapping("/menuitems")
public class MenuItemController {

    @Autowired
    private MenuItemService service;

    // SAVE
    @PostMapping
    public ResponseEntity<ResponseStructure<MenuItem>> saveMenuItem(@RequestBody MenuItem item) {

        MenuItem saved = service.saveMenuItem(item);

        ResponseStructure<MenuItem> res = new ResponseStructure<>();
        res.setStatusCode(HttpStatus.CREATED.value());
        res.setMessage("Menu item saved successfully");
        res.setData(saved);

        return new ResponseEntity<>(res, HttpStatus.CREATED);
    }

    // GET ALL
    @GetMapping
    public ResponseEntity<ResponseStructure<List<MenuItem>>> getAllMenuItems() {

        List<MenuItem> list = service.getAllMenuItems();

        ResponseStructure<List<MenuItem>> res = new ResponseStructure<>();
        res.setStatusCode(HttpStatus.OK.value());
        res.setMessage("All menu items fetched");
        res.setData(list);

        return new ResponseEntity<>(res, HttpStatus.OK);
    }

    // GET BY ID
    @GetMapping("/{id}")
    public ResponseEntity<ResponseStructure<MenuItem>> getById(@PathVariable int id) {

        MenuItem item = service.getMenuItemById(id);

        ResponseStructure<MenuItem> res = new ResponseStructure<>();
        res.setStatusCode(HttpStatus.OK.value());
        res.setMessage("Menu item found");
        res.setData(item);

        return new ResponseEntity<>(res, HttpStatus.OK);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseStructure<String>> delete(@PathVariable int id) {

        service.deleteMenuItem(id);

        ResponseStructure<String> res = new ResponseStructure<>();
        res.setStatusCode(HttpStatus.OK.value());
        res.setMessage("Menu item deleted");
        res.setData("Deleted successfully");

        return new ResponseEntity<>(res, HttpStatus.OK);
    }
}