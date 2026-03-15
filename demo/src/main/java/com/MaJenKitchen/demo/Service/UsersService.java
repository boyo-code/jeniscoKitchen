package com.MaJenKitchen.demo.Service;

import com.MaJenKitchen.demo.Model.Users;
import com.MaJenKitchen.demo.Repository.UsersRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsersService {
    private final UsersRepo usersRepo;

    public UsersService(UsersRepo usersRepo) {
        this.usersRepo = usersRepo;
    }

    public Users createUser(Users users) {
        return usersRepo.save(users);
    }

    public Users getUser(long id) {
        return usersRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("user not found"));
    }

    public void delete(long id) {
        usersRepo.deleteById(id);
    }

    public Users updateUser(long id, Users updateUser) {
        Users existingUser = usersRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("user not found"));
        if (updateUser.getEmail() != null) {
            existingUser.setEmail(updateUser.getEmail());
        }
        if (updateUser.getName() != null) {
            existingUser.setName(updateUser.getName());
        }
        if (updateUser.getPassword() != null) {
            existingUser.setPassword(updateUser.getPassword());
        }
        return usersRepo.save(existingUser);
    }
    public List<Users> getAllUsers(){
       return usersRepo.findAll();
    }
}
