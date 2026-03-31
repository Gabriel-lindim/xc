package com.java.autbat.api.controllers;

import com.java.autbat.domain.models.Usermodel;
import com.java.autbat.api.dto.userRequest;
import com.java.autbat.api.dto.userResponce;
import com.java.autbat.domain.services.userservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private userservice userService;

    @GetMapping("/GetAllUsers")
    public ResponseEntity<Iterable<Usermodel>> GetAllUsers() {
        Iterable<Usermodel> users = userService.GetAllUsers();
        return ResponseEntity.ok(users);

    }

    @GetMapping("/UserGet")
    public ResponseEntity<userResponce> Getbyemail (@RequestParam String email){
        Usermodel m = userService.GetByemail(email);
        if (m == null) return ResponseEntity.notFound().build();
        userResponce r = new userResponce();
        r.setIdUser(m.getId());
        r.setEmail(m.getEmail());
        r.setPassword(m.getPassword());
        return ResponseEntity.ok(r);
    }
    @PostMapping("/UserPost")
    public ResponseEntity<userResponce> CreateUser (@RequestBody userRequest userRequest){
        // map DTO -> domain model
        Usermodel model = new Usermodel();
        model.setEmail(userRequest.getEmail());
        model.setPassword(userRequest.getPassword());

        String result = userService.CreateUsers(model);

        // prepare response
        userResponce response = new userResponce();
        response.setIdUser(model.getId());
        response.setEmail(model.getEmail());
        response.setPassword(model.getPassword());

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @DeleteMapping("/UserDel/{id}")
    public ResponseEntity<Void> DeleteUser (@PathVariable Long id){
        boolean ok = userService.DeleteUser(id);
        if (!ok) return ResponseEntity.notFound().build();
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/UserUpdt")
    public ResponseEntity<userResponce> UpdateUser (@RequestBody userRequest userRequest){
        Usermodel model = new Usermodel();
        model.setId(userRequest.getIdUser());
        model.setEmail(userRequest.getEmail());
        model.setPassword(userRequest.getPassword());

        Usermodel updated = userService.UpdateUser(model);
        if (updated == null) return ResponseEntity.notFound().build();

        userResponce r = new userResponce();
        r.setIdUser(updated.getId());
        r.setEmail(updated.getEmail());
        r.setPassword(updated.getPassword());

        return ResponseEntity.ok(r);
    }

}