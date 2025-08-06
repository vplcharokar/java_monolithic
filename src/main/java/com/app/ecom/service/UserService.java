package com.app.ecom.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.app.ecom.dto.AddressDTO;
import com.app.ecom.dto.UserRequest;
import com.app.ecom.dto.UserResponse;
import com.app.ecom.model.Address;
import com.app.ecom.model.User;
import com.app.ecom.repository.UserRepository;

@Service
public class UserService {

	private final UserRepository userRepository;

	public UserService(UserRepository userRepository) {
		this.userRepository = userRepository;
	}

	public List<UserResponse> fetchAllUsers() {
		return userRepository.findAll().stream().map(this::mapToUserResponse).collect(Collectors.toList());
	}

	public UserResponse fetchUser(Long id) {
		return userRepository.findById(id).map(this::mapToUserResponse).orElseThrow();

	}

	public void addUser(UserRequest userRequest) {
		User user = new User();
		updateUserFromRequestUser(user, userRequest);
		userRepository.save(user);
	}

	private void updateUserFromRequestUser(User user, UserRequest userRequest) {
		// TODO Auto-generated method stub
		user.setFirstName(userRequest.getFirstName());
		user.setLastName(userRequest.getLastName());
		user.setEmail(userRequest.getEmail());
		user.setPhone(userRequest.getPhone());
		if (userRequest.getAddressDTO() != null) {
			Address address = new Address();
			address.setStreet(userRequest.getAddressDTO().getStreet());
			address.setState(userRequest.getAddressDTO().getState());
			address.setZipcode(userRequest.getAddressDTO().getZipcode());
			address.setCity(userRequest.getAddressDTO().getCity());
			address.setCountry(userRequest.getAddressDTO().getCountry());
			user.setAddress(address);
		}

	}

	public boolean updateUser(Long id, UserRequest updatedUser) {
		return userRepository.findById(id).map(existingUser -> {
			updateUserFromRequestUser(existingUser, updatedUser); // Added semicolon
			userRepository.save(existingUser);
			return true;
		}).orElseThrow(); // You might want to specify an exception type
	}

	private UserResponse mapToUserResponse(User user) {
		UserResponse response = new UserResponse();
		response.setUserId(String.valueOf(user.getUserId()));
		response.setFirstName(user.getFirstName());
		response.setLastName(user.getLastName());
		response.setEmail(user.getEmail());
		response.setPhone(user.getPhone());
		response.setRole(user.getRole());

		if (user.getAddress() != null) {
			AddressDTO addressDTO = new AddressDTO();
			addressDTO.setStreet(user.getAddress().getStreet());
			addressDTO.setCity(user.getAddress().getCity());
			addressDTO.setState(user.getAddress().getState());
			addressDTO.setCountry(user.getAddress().getCountry());
			addressDTO.setZipcode(user.getAddress().getZipcode());
			response.setAddressDTO(addressDTO);
		}
		return response;
	}
}
