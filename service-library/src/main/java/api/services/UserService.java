package api.services;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import api.dtos.UserDTO;

public interface UserService {
	
	@PostMapping("/users/create-user")
	ResponseEntity<?> createUser(@RequestBody UserDTO userDTO);
	
	@PostMapping("/users/update-user")
	ResponseEntity<?> updateUser(@RequestBody UserDTO userDTO);
	
	@PostMapping("/users/delete-user")
	ResponseEntity<?> deleteUser(@RequestParam String email);
	
	@GetMapping("/users/user-details")
	ResponseEntity<?> userDetails(@RequestParam("emailAddress") String emailAddress);
}
