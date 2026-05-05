package com.sheik.User_Management.Controller;


import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.sheik.User_Management.DTO.UserDTO;
import com.sheik.User_Management.Entity.User;
import com.sheik.User_Management.Service.UserService;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    //constructor Injection
    public UserController(UserService userService) {
        this.userService = userService;
    }

       //Get All Users
//    @GetMapping
//    public List<UserDTO> getAllUsers() {
//        return userService.getAllUsers();
//    }
    @GetMapping
    public Page<UserDTO> getUsers(@RequestParam(defaultValue = "0") int page,
    		@RequestParam(defaultValue = "5")int size,
    		@RequestParam(defaultValue = "id") String sortBy){
    	return userService.getUsers(page,size,sortBy);
    }

    //get User By ID
    @GetMapping("/{id}")
    public UserDTO getUserById(@PathVariable Long id) {
        return userService.getUserById(id);
    }
    
    //update by ID 
    @PutMapping("/{id}") 
    public UserDTO updateUser(@PathVariable Long id,@RequestBody User user) {
    	return userService.updateUser(id,user);
    }
    

    //Delete User
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return "User deleted successfully";
    }
    
    //searchAPI
    @GetMapping("/search")
    public List<UserDTO> searchDTO(@RequestParam String userName){
    	return userService.seachUser(userName);
    }
    
    
}