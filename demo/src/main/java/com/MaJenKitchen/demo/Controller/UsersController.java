package com.MaJenKitchen.demo.Controller;

import com.MaJenKitchen.demo.Model.Users;
import com.MaJenKitchen.demo.Service.UsersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UsersController {

    private  final UsersService usersService;

    public UsersController(UsersService usersService) {
        this.usersService = usersService;
    }

    @PostMapping
    public Users createUser (@RequestBody Users users){
       return usersService.createUser( users);
    }
    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable Long id){
        usersService.delete(id);
    }
    @PatchMapping("/{id}")
    public Users UpdateUser(@PathVariable long id, @RequestBody Users users){
        return usersService.updateUser(id,users);
    }
    @GetMapping
    public List<Users> GetAllUsers(){
        return usersService.getAllUsers();
    }
}
