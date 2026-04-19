package com.user_project_task_management.day3.service;


import com.user_project_task_management.day3.dtos.UpdateUserDTO;
import com.user_project_task_management.day3.dtos.UserRequestDTO;
import com.user_project_task_management.day3.dtos.UserResponseDTO;
import com.user_project_task_management.day3.entity.User;
import com.user_project_task_management.day3.exception.UserEmailExistsException;
import com.user_project_task_management.day3.exception.UserNameExistsException;
import com.user_project_task_management.day3.exception.UserNotFoundException;
import com.user_project_task_management.day3.exception.UserPasswordExistsException;
import com.user_project_task_management.day3.repository.UserRepository;
import org.modelmapper.ModelMapper;
import org.slf4j.LoggerFactory;
import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ModelMapper modelMapper;

    private static final Logger logger = LoggerFactory.getLogger(UserService.class);

    public UserResponseDTO createUser(UserRequestDTO userRequestDTO)
    {
        if(userRequestDTO.getUserEmail()!=null && userRepository.existsByUserEmail(userRequestDTO.getUserEmail()))
        {
            throw new UserEmailExistsException("email exists!");
        }

        User user = modelMapper.map(userRequestDTO,User.class);
        User savedUser = userRepository.save(user);
        logger.info("user created!");
        UserResponseDTO userResponseDTO = modelMapper.map(savedUser,UserResponseDTO.class);
        return userResponseDTO;
    }

    public UserResponseDTO getUser(Long userId)
    {
        User user = userRepository.findById(userId).orElseThrow(
                ()-> new UserNotFoundException("user not found!")
        );

        return modelMapper.map(user,UserResponseDTO.class);
    }

    public List<UserResponseDTO> getAllUsers()
    {
        List<UserResponseDTO>resUserList = new ArrayList<>();
        List<User> allUsers = userRepository.findAll();
        for(User eachUser:allUsers)
        {
            resUserList.add(modelMapper.map(eachUser,UserResponseDTO.class));
        }
        return resUserList;
    }

    public UserResponseDTO updateUser(Long userId, UpdateUserDTO updateUserDTO) {
        User user = userRepository.findById(userId).orElseThrow(
                () -> new UserNotFoundException("user not found!")
        );
        if(updateUserDTO.getUserName()!=null)
        {
            user.setUserName(updateUserDTO.getUserName());
        }
        if(updateUserDTO.getUserPassword()!=null)
        {
            user.setUserPassword(updateUserDTO.getUserPassword());
        }

        if (updateUserDTO.getUserEmail() != null && userRepository.existsByUserEmail(updateUserDTO.getUserEmail())==false) {
            logger.info("user email updated");
            user.setUserEmail(updateUserDTO.getUserEmail());
        }
        else {
            throw new UserEmailExistsException("user email exists!");
        }
        user.setUpdatedAt(LocalDateTime.now());
        User savedUser = userRepository.save(user);
        logger.info("user updated!");
        return modelMapper.map(savedUser,UserResponseDTO.class);
    }

    public void deleteUser(Long userId)
    {
        User user = userRepository.findById(userId).orElseThrow(
                () -> new UserNotFoundException("user not found!")
        );

        userRepository.delete(user);
        logger.info("user deleted!");
    }
}
