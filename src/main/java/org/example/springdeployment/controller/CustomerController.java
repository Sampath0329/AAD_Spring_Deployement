package org.example.springdeployment.controller;

import lombok.RequiredArgsConstructor;
import org.example.springdeployment.entity.Customer;
import org.example.springdeployment.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/customer")
@RequiredArgsConstructor
public class CustomerController {
    // Assuming you have a CustomerService injected
     private final CustomerService customerService;



     @GetMapping
     public ResponseEntity<List<Customer>> getAllCustomers() {
         return ResponseEntity.ok(customerService.getAllCustomers());
     }

     @GetMapping("/{id}")
     public ResponseEntity<Customer> getCustomerById(@PathVariable int id) {
         return ResponseEntity.ok(customerService.getCustomerById(id));
     }

     @PostMapping()
     public ResponseEntity<Customer> createCustomer(@RequestBody Customer customer) {
         return ResponseEntity.ok(customerService.createCustomer(customer));
     }

     @PutMapping
     public ResponseEntity<Customer> updateCustomer(@RequestBody Customer customer) {
         return ResponseEntity.ok(customerService.updateCustomer(customer));
     }

     @DeleteMapping("/{id}")
     public ResponseEntity<Void> deleteCustomer(@PathVariable int id) {
         customerService.deleteCustomer(id);
         return ResponseEntity.noContent().build();
     }
    // Uncomment the above methods and implement the CustomerService to make this controller functional.
}
