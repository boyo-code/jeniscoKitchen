package com.MaJenKitchen.demo.Repository;

import com.MaJenKitchen.demo.Model.Users;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsersRepo extends JpaRepository<Users,Long> {
}
