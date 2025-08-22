package com.example.blogapp.service;

import com.example.blogapp.entities.User;
import com.example.blogapp.payload.UserDto;
import com.example.blogapp.repositories.UserReposiory;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import com.example.blogapp.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService{

    @Autowired
    private UserReposiory userReposiory;

    @Autowired
    private ModelMapper modelMapper;

    @Override
    public UserDto createUser(UserDto userDto) {
        User user = dtoToUser(userDto);
        User u = userReposiory.save(user);
        return userToDto(u);
    }

    @Override
    public UserDto updateUser(UserDto userDto, Integer userId) {
        User u = userReposiory.findById(userId).orElseThrow(() -> new ResourceNotFoundException("userId",userId));
        u.setAbout(userDto.getAbout());
        u.setEmail(userDto.getEmail());
        u.setName(userDto.getName());
        u.setPassword(userDto.getPassword());
        User uy = userReposiory.save(u);
        return userToDto(uy);
    }

    @Override
    public UserDto getUserById(Integer userId) {
        User u = userReposiory.findById(userId).orElseThrow(() -> new ResourceNotFoundException("userId",userId));
        return userToDto(u);
    }

    @Override
    public List<UserDto> getAllUser() {
        List<User> users = userReposiory.findAll();
        List<UserDto> userDtos = users.stream().map(e -> userToDto(e)).collect(Collectors.toList());
        return userDtos;
    }

    @Override
    public void deleteUser(Integer userId) {
        userReposiory.deleteById(userId);
    }

    public User dtoToUser(UserDto userDto){
        User user = modelMapper.map(userDto,User.class);
        return user;
    }

    public UserDto userToDto(User user){
        UserDto userDto = modelMapper.map(user,UserDto.class);
        return userDto;
    }

}
