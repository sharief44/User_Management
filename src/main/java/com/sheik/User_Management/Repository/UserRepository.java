package com.sheik.User_Management.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sheik.User_Management.DTO.UserDTO;
import com.sheik.User_Management.Entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

	UserDTO save(UserDTO userDTO);

}
