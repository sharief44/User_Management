package com.sheik.User_Management.Service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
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
	
	//DTO -> Entity
	public User mapToEntity(UserDTO userDTO) {
		 
		User user =new User();
		
		user.setUserId(userDTO.getUserId());
		user.setUserName(userDTO.getUserName());
		user.setEmail(userDTO.getEmail());
		return user;
	}
	
//	//create user
//	public UserDTO createUser(UserDTO userDTO) {
//		User  user = mapToEntity(userDTO);
//	return mapToDTO(userRepository.save(user));
//	}
	
	//get all users by pagination
	public Page<UserDTO> getUsers(int page, int size, String sortBy) {
	    Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));

	    return userRepository.findAll(pageable)
	            .map(this::mapToDTO);
	}
	
	
	
	//searchAPI
	public List<UserDTO> seachUser(String userName){
		return userRepository.findByUserNameContainingIgnoreCase (userName)
				.stream()
				.map(this::mapToDTO)
				.toList();
	}
	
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

    //update user
	public UserDTO updateUser(Long id, User updatedUser) {
		
         User existing = userRepository.findById(id).orElseThrow(()-> new RuntimeException("user not found"));
		 
        existing.setUserName(updatedUser.getUserName());
         existing.setEmail(updatedUser.getEmail());
		
		return mapToDTO(userRepository.save(existing));
	}



}
