package org.example.bank.Controller;

import org.example.bank.Model.Customer;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/customer")
public class CustomerController {
    ArrayList<Customer> customers = new ArrayList<>();

    @GetMapping("/get")
    public ArrayList<Customer> getCustomers() {
        return customers;
    }

    @PostMapping("/add")
    public String addCustomer(@RequestBody Customer customer) {
        customers.add(customer);
        return "Customer added successfully";
    }

    @PutMapping("/update/{index}")
    public String updateCustomer(@PathVariable int index, @RequestBody Customer customer) {
        customers.set(index, customer);
        return "Customer updated successfully";
    }

    @DeleteMapping("/delete/{index}")
    public String deleteCustomer(@PathVariable int index) {
        customers.remove(index);
        return "Customer deleted successfully";
    }

    @PutMapping("/deposit/{index}")
    public String deposit(@PathVariable int index, @RequestBody double amount) {
        Customer c = customers.get(index);
        c.setBalance(c.getBalance() + amount);
        return "Deposit completed successfully";
    }

    @PutMapping("/withdraw/{index}")
    public String withdraw(@PathVariable int index, @RequestBody double amount) {
        Customer c = customers.get(index);
        c.setBalance(c.getBalance() - amount);
        return "Withdraw completed successfully";
    }
}
