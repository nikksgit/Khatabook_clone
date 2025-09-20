package com.Khatabook.Service;

import com.Khatabook.Dao.CustomerDao;
import com.Khatabook.Model.Customer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CustomerService {

    @Autowired
    private CustomerDao customerDao;

    //viewAllCustomer
    public ResponseEntity<List<Customer>> allCustomers(){
        return new ResponseEntity<>(customerDao.findAll(), HttpStatus.OK);
    }

    //addCustomer
    public ResponseEntity<String> addCustomer(Customer customer){
        if (customerDao.findByMobileNumber(customer.getMobileNumber()).isPresent()){
            return new ResponseEntity<>("Duplicate entry: Mobile Number already exists", HttpStatus.CONFLICT);
        }
        if (customerDao.findByNameAndAddress(customer.getName(), customer.getAddress()).isPresent()){
            return new ResponseEntity<>("Duplicate entry: Name and Address ready exists", HttpStatus.CONFLICT);
        }
        if (customerDao.findByNameAndMobileNumber(customer.getName(), customer.getMobileNumber()).isPresent()){
            return new ResponseEntity<>("Duplicate entry: Name and Mobile Number already exists", HttpStatus.CONFLICT);
        }

        customerDao.save(customer);
      return new ResponseEntity<>("Successfull", HttpStatus.CREATED);
    }

    //delete
    public ResponseEntity<String> deleteCustomer(Integer id) {
        if (!customerDao.existsById(id)){
            return new ResponseEntity<>("customer not found", HttpStatus.NOT_FOUND);
        }
        customerDao.deleteById(id);
        return new ResponseEntity<>("Successfully deleted", HttpStatus.OK);

    }


    public ResponseEntity<Customer> getCustomerById(Integer id) {
        return customerDao.findById(id)
                .map(customer -> new ResponseEntity<>(customer, HttpStatus.OK)).
                orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    public ResponseEntity<String> UpdateCustomer(Integer id, Customer updated) {
        Optional<Customer> existingOpt = customerDao.findById(id);
        if (existingOpt.isEmpty()){
            return new ResponseEntity<>("customer not found", HttpStatus.NOT_FOUND);
        }
        Customer existing = existingOpt.get();

        if (!existing.getMobileNumber().equals(updated.getMobileNumber())&&
             customerDao.findByMobileNumber(updated.getMobileNumber()).isPresent()){
            return new ResponseEntity<>("Mobile Number already exist", HttpStatus.CONFLICT);
        }

        if (customerDao.findByNameAndAddress(updated.getName(), updated.getAddress()).filter(
                c -> !c.getId().equals(id)).isPresent()){
            return new ResponseEntity<>("Duplicate entry: Name and Address already exist",
                    HttpStatus.CONFLICT);
        }

        if (customerDao.findByNameAndMobileNumber(updated.getName(), updated.getMobileNumber()).filter(
                c -> !c.getId().equals(id)).isPresent()){
            return new ResponseEntity<>("Duplicate entry: Name and Mobile already exist", HttpStatus.CONFLICT);
        }

        existing.setName(updated.getName());
        existing.setAddress(updated.getAddress());
        existing.setMobileNumber(updated.getMobileNumber());

        customerDao.save(existing);

        return new ResponseEntity<>("Successfully updated", HttpStatus.OK);
    }
}
