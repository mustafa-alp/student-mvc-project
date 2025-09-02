package com.mustafa.deneme.user;


import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.util.List;



@RestController
@RequestMapping("/users")
@RequiredArgsConstructor

public class UserController {
    private final UserService userService;


    @PostMapping
    ResponseEntity<UserEntity> createUser(@RequestBody UserEntity userEntity){
        UserEntity createdUser = userService.createUser(userEntity);
       
        return ResponseEntity.ok(createdUser);
    }


    @GetMapping
    ResponseEntity<List<UserDto>> findAllUser(){
        return ResponseEntity.ok(userService.getAllUser());
    }

    


    @GetMapping("/{id}")
    ResponseEntity<UserEntity> findUserById(@PathVariable("id") Long id){
        return ResponseEntity.ok(userService.getUserById(id));
    }


    @GetMapping("/by-name")
    ResponseEntity<List<UserEntity>> findByName(@RequestParam("userName") String userName){
        return ResponseEntity.ok(userService.getByName(userName));
    }


    @PutMapping("/{id}")
    public ResponseEntity<UserEntity> updateUser(@PathVariable Long id, @RequestBody UserDto dto) {
        UserEntity updated = userService.updateUser(id, dto);
        return ResponseEntity.ok(updated);
    }


    
    @PutMapping("/{id}/change-number")
    ResponseEntity<UserEntity> changeUserNumber(@PathVariable("id") Long id, @RequestParam("newNumber") int newNumber, @RequestHeader("userRole") String userRole) {
        UserEntity userEntity = userService.getUserById(id);
        if ("ADMIN".equals(userRole)) { // Header dan gelen role kontrol ediliyor!
            userEntity.setNumber(newNumber);
            userService.updateUser(userEntity);
            return ResponseEntity.ok(userEntity);
        } else {
            return ResponseEntity.status(403).build();
        }
    }

    

    @DeleteMapping("/{id}")
    ResponseEntity<Void> deleteById(@PathVariable("id") Long id) {
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/by-name/{username}")
    ResponseEntity<Void> deleteByName(@PathVariable("username") String userName){
        userService.deleteByName(userName);
        return ResponseEntity.noContent().build();
    }
}
