package com.sheik.User_Management.Service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.sheik.User_Management.DTO.UserDTO;
import com.sheik.User_Management.Entity.User;
import com.sheik.User_Management.Repository.UserRepository;

@Service
public class UserService {
	
	private final UserRepository userRepository;
	
	public UserService(UserRepository userRepository) {
		this.userRepository=userRepository;
	}
	
	
	
	
	//entity -> DTO
	public UserDTO mapToDTO(User user) {
	 
		UserDTO dto = new UserDTO();
		dto.setUserId(user.getUserId());
		dto.setUserName(user.getUserName());
		dto.setEmail(user.getEmail());
		return dto;
	}
	 
	public User mapToEntity(UserDTO userDTO) {
		 
		User user =new User();
		
		user.setUserId(userDTO.getUserId());
		user.setUserName(userDTO.getUserName());
		user.setEmail(userDTO.getEmail());
		return user;
	}
	
	
	
	
	//create user
	public UserDTO createUser(UserDTO userDTO) {
		User  user = mapToEntity(userDTO);
	return mapToDTO(userRepository.save(user));
	}
	
	
	//get all users
	public List<UserDTO> getAllUsers(){
		return userRepository.findAll()
				.stream()
				.map(this::mapToDTO)
				.collect(Collectors.toList());	
		}
	
	//get user by Id
	
	// ✅ Get User By ID
    public UserDTO getUserById(Long id) {
        User user= userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return mapToDTO(user);
    }


	
	
	//delete User by Id
	
    public void deleteUser(Long id) {
    	userRepository.deleteById(id);
    }



	public UserDTO updateUser(Long id, User updatedUser) {
		
         User existing = userRepository.findById(id).orElseThrow(()-> new RuntimeException("user not found"));
		 
        existing.setUserName(updatedUser.getUserName());
         existing.setEmail(updatedUser.getEmail());
		
		return mapToDTO(userRepository.save(existing));
	}



}
