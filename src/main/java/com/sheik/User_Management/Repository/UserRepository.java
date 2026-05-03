package com.sheik.User_Management.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.sheik.User_Management.DTO.UserDTO;
import com.sheik.User_Management.Entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

	UserDTO save(UserDTO userDTO);
	
	Page<User> findAll(Pageable pageable);
	
	List<User> findByUserNameContainingIgnoreCase (String userName);
	
	Optional<User> findByEmail(String email);
}
