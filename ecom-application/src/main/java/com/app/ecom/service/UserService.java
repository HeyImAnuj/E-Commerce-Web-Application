package com.app.ecom.service;

import com.app.ecom.dto.AddressDTO;
import com.app.ecom.dto.UserRequest;
import com.app.ecom.dto.UserResponse;
import com.app.ecom.model.Address;
import com.app.ecom.model.User;
import com.app.ecom.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    public final UserRepository userRepository;

    public List<UserResponse> fetchAllUsers(){
        List<User> userList = userRepository.findAll();
        List<UserResponse> userResponse = new ArrayList<>();
        for(User user : userList){
            UserResponse response = mapToUserResponse(user);
            userResponse.add(response);
        }

        return userResponse;
    }

    public void addUser(UserRequest userRequest){
        User user = new User();
        updateUserFromRequest(user,userRequest);
        userRepository.save(user);
    }

    public UserResponse fetchUser(Long id) {
        if(userRepository.findById(id).isPresent()){
            return mapToUserResponse(userRepository.findById(id).get());
        };
        return null;
    }

    public Boolean updateUser(Long id, UserRequest updateUserRequest){

        return userRepository.findById(id)
                .map(existingUser -> {
                    updateUserFromRequest(existingUser,updateUserRequest);
                    userRepository.save(existingUser);
                    return true;
                }).orElse(false);

    }


    private UserResponse mapToUserResponse(User user){
        UserResponse userResponse = new UserResponse();
        userResponse.setFirstName(user.getFirstName());
        userResponse.setLastName(user.getLastName());
        userResponse.setEmail(user.getEmail());
        userResponse.setPhone(user.getPhone());
        userResponse.setRole(user.getRole());
        userResponse.setId(String.valueOf(user.getId()));

        if(user.getAddress() != null){
            AddressDTO addressResponse = new AddressDTO();
            addressResponse.setStreet(user.getAddress().getStreet());
            addressResponse.setCity(user.getAddress().getCity());
            addressResponse.setState(user.getAddress().getState());
            addressResponse.setCountry(user.getAddress().getCountry());
            addressResponse.setZipCode(user.getAddress().getZipCode());
            userResponse.setAddress(addressResponse);
        }

        return userResponse;
    }

    private void updateUserFromRequest(User user,UserRequest userRequest){
        user.setFirstName(userRequest.getFirstName());
        user.setLastName(userRequest.getLastName());
        user.setEmail(userRequest.getEmail());
        user.setPhone(userRequest.getPhone());
        if(userRequest.getAddress() != null){
            Address addressRequest = new Address();
            addressRequest.setStreet(userRequest.getAddress().getStreet());
            addressRequest.setCity(userRequest.getAddress().getCity());
            addressRequest.setState(userRequest.getAddress().getState());
            addressRequest.setCountry(userRequest.getAddress().getCountry());
            addressRequest.setZipCode(userRequest.getAddress().getZipCode());
            user.setAddress(addressRequest);
        }

    }
}
