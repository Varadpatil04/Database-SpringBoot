package com.Spring.DB_Fundamentals.Controller;

import com.Spring.DB_Fundamentals.DTO.MyDto;
import com.Spring.DB_Fundamentals.Service.MyService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class MyController {

    @Autowired
    private MyService myService;

    @PostMapping("/addUsers")
    public ResponseEntity<String> addUser(@Valid
                                              @RequestBody List<MyDto> myDto){
        myService.addUsers(myDto);
        return new ResponseEntity<>("Users added", HttpStatus.CREATED);
    }

    @GetMapping("/find/{age}/{address}")
    public ResponseEntity<List<MyDto>> getByageAndAddress(@Valid @PathVariable int age,@Valid @PathVariable String address){
        List<MyDto> user = myService.getByAgeAndAddress(age,address);
        return new ResponseEntity<>(user,HttpStatus.FOUND);
    }

    @GetMapping("/getAll")
    public ResponseEntity<List<MyDto>> getAll(){
        List<MyDto> user = myService.getAll();
        return new ResponseEntity<>(user,HttpStatus.FOUND);
    }

    @GetMapping("/getByName")
    public ResponseEntity<MyDto> getUserByNAme(@RequestParam String name){
        MyDto user = myService.getUserByName(name);
        return new ResponseEntity<>(user,HttpStatus.OK);
    }

    @PutMapping("update/{id}")
    public ResponseEntity<MyDto> updateAddress(@PathVariable int id,@RequestParam String address){

        MyDto user = myService.updateAddress(id,address);

        return ResponseEntity.status(HttpStatus.OK).body(user);
    }

    @DeleteMapping("/delete/{age}")
    public ResponseEntity<String> deleteUser(@PathVariable int age){
        myService.deleteUser(age);
        return ResponseEntity.status(HttpStatus.OK).body("User Deleted");
    }

}
