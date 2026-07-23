package com.example.finance_dashboard.Services;

import com.example.finance_dashboard.Entity.User;
import com.example.finance_dashboard.Repositories.UserRepository;
import com.example.finance_dashboard.dtos.request.User.CreateUserRequestDto;
import com.example.finance_dashboard.dtos.request.User.UpdateUserRoleRequestDto;
import com.example.finance_dashboard.dtos.request.User.UpdateUserStatusRequestDto;
import com.example.finance_dashboard.dtos.response.User.DeleteUserResponseDto;
import com.example.finance_dashboard.dtos.response.User.UserResponseDto;
import com.example.finance_dashboard.exceptions.DuplicateResourceException;
import com.example.finance_dashboard.exceptions.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
    public UserResponseDto createUser(User request) {
        if (userRepository.existsByEmail(request.getEmail())){
            throw new DuplicateResourceException("User already exists with email: " + request.getEmail());
        }
        else{
            return mapToUserResponseDto(userRepository.save(request));
        }
    }
    public List<UserResponseDto> getAllUsers() {
        List<User> users = userRepository.findAll();
        return users.stream()
                .map(this::mapToUserResponseDto)
                .toList();
    }
    public UserResponseDto getUserById(Long id){
        User user=userRepository.findById(id)
                .orElseThrow(() ->new ResourceNotFoundException("User Not Found with Id:"+id));
        return mapToUserResponseDto(user);
    }
    public UserResponseDto updateUserRole(UpdateUserRoleRequestDto updateRole,Long id){
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User Not Found with Id:"+id));
        user.setRoleName(updateRole.getRoleName());
        User updatedUser=userRepository.save(user);
        return mapToUserResponseDto(updatedUser);
    }
    public UserResponseDto updateUserStatus(UpdateUserStatusRequestDto updateStatus, Long id){
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User Not Found with Id:"+id));
        user.setStatus(updateStatus.getStatus());
        User updatedUser=userRepository.save(user);
        return mapToUserResponseDto(updatedUser);
    }
    public DeleteUserResponseDto deleteUser(Long id){
        User user=userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User Not Found with Id:"+id));
        userRepository.deleteById(id);
        return new DeleteUserResponseDto(
                user.getId(),
                user.getName(),
                user.getEmail()
        );
    }
    private UserResponseDto mapToUserResponseDto(User user) {
        return new UserResponseDto(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getRoleName(),
                user.getStatus(),
                user.getCreatedAt()
        );
    }


}
