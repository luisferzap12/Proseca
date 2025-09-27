package com.Proseca.Proseca.Full.Stack.controller;

import com.Proseca.Proseca.Full.Stack.exception.UserNotFoundException;
import com.Proseca.Proseca.Full.Stack.model.User;
import com.Proseca.Proseca.Full.Stack.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.nio.file.attribute.UserPrincipalNotFoundException;
import java.util.List;

@RestController
@CrossOrigin("http://localhost:3000")
public class UserController {

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/user")
    User newUser(@RequestBody User newUser) {
        return userRepository.save(newUser);
    }

    @GetMapping("/users")
    List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @GetMapping("/user/{id}")
    User getUserById(@PathVariable Long id) {
        return userRepository.findById(id)
                .orElseThrow(() ->new UserNotFoundException(id));

    }

    @PutMapping("/user/{id}")
    User updateUser(@RequestBody User newUser,  @PathVariable Long id) {
        return userRepository.findById(id)
                .map(user -> {
                    user.setName(newUser.getName());
                    user.setEmail(newUser.getEmail());
                    user.setLastName(newUser.getLastName());
                    user.setPhone(newUser.getPhone());
                    user.setUsertype(newUser.getUsertype());
                    return userRepository.save(user);
                } ).orElseThrow(() ->new UserNotFoundException(id));
    }

    @DeleteMapping("/user/{id}")
    String deleteUser(@PathVariable Long id) {
        if(!userRepository.existsById(id)){
            throw new UserNotFoundException(id);

        }
        userRepository.deleteById(id);
        return "El usuario con id " + id + " ha sido eliminado con exito";
    }

}
