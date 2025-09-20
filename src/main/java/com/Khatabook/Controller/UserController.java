package com.Khatabook.Controller;

import com.Khatabook.Model.User;
import com.Khatabook.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.*;

@RestController
@Component
@RequestMapping("khatabook/User")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/create")
    public ResponseEntity<String> newUser(@RequestBody User user){
        return userService.newUser(user);
    }

    @DeleteMapping("delete/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable Long id){
        return userService.deleteUser(id);
    }

    @PutMapping("update/{id}")
    public ResponseEntity<String> updateUser (@PathVariable long id, @RequestBody User updated){
        return userService.updateUser(id, updated);
    }
}
