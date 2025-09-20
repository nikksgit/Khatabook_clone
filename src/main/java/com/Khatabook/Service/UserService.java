package com.Khatabook.Service;
import com.Khatabook.Dao.UserDao;
import com.Khatabook.Model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    private UserDao userDao;

    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public ResponseEntity<String> newUser(User user) {
        if (userDao.existsByUserName(user.getUserName())){
            return new ResponseEntity<>("username aready exists", HttpStatus.CONFLICT);
        }

        if (userDao.existsByMobileNumber(user.getMobileNumber())){
            return new ResponseEntity<>("Mobile Number already exists", HttpStatus.CONFLICT);
        }
          userDao.save(user);
          return new ResponseEntity<>("User successfully added", HttpStatus.OK);
    }

    public ResponseEntity<String> deleteUser(Long id) {
        if (!userDao.existsById(id)){
            return new ResponseEntity<>("User not found", HttpStatus.NOT_FOUND);
        }
        userDao.deleteById(id);
        return new ResponseEntity<>("User successfully deleted", HttpStatus.OK);
    }

    public ResponseEntity<String> updateUser(long id, User updated) {
        if (!userDao.existsById(id)){
            return new ResponseEntity<>("user not found", HttpStatus.NOT_FOUND);
        }
        if (userDao.existsByUserName(updated.getUserName())){
            return new ResponseEntity<>("User name already exists", HttpStatus.CONFLICT);
        }
        if (userDao.existsByMobileNumber(updated.getMobileNumber())){
            return new ResponseEntity<>("Mobile number already Exists", HttpStatus.CONFLICT);
        }
        userDao.save(updated);
        return new ResponseEntity<>("successfully updated", HttpStatus.OK);
    }


    public boolean login(String userName, String password) {
        return userDao.findByUserName(userName).
                map(user -> passwordEncoder.matches(password, user.getPassword())).
                orElse(false);
    }

    public void resetPassword(User user, String newPassword){
        user.setPassword(passwordEncoder.encode(newPassword));
        userDao.save(user);
    }
}
