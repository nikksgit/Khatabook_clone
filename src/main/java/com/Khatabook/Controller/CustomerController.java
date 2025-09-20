package com.Khatabook.Controller;
import com.Khatabook.Dao.CustomerDao;
import com.Khatabook.Model.Customer;
import com.Khatabook.Service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;


@RestController
@RequestMapping("/khatabook/customer")
public class CustomerController {
    @Autowired
    private CustomerService customerService;
    @Autowired
    private CustomerDao customerDao;

    @GetMapping("/allCustomer")
    public ResponseEntity<List<Customer>> allCustomers(){
        return customerService.allCustomers();
    }

    @PostMapping("/addCustomer")
    public ResponseEntity<String> addCustomer(@RequestBody Customer customer){
        return customerService.addCustomer(customer);
    }

    @DeleteMapping("/delete/{Id}")
    public ResponseEntity<String> deleteCustomer(@PathVariable Integer id){
        return customerService.deleteCustomer(id);
    }

    @GetMapping("/view/{id}")
    public ResponseEntity<Customer> getCustomerById (@PathVariable Integer id){
        return customerService.getCustomerById(id);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<String> updateCustomer(@PathVariable Integer id, @RequestBody Customer updated){
        return customerService.UpdateCustomer(id,updated);
    }
}
