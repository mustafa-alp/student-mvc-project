package com.mustafa.deneme.user;

import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;


@Service
public class UserService {   // CRUD komutları buraya yazılmış
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }


    // Bu yapı DtO örneği
    public List<UserDto> getAllUser(){

        List<UserEntity> users = userRepository.findAll();

        ArrayList<UserDto>  usersDtos = new ArrayList<>();
        for (UserEntity user : users){
            UserDto dto = new UserDto();
            dto.setUserName(user.getUserName());
            dto.setLastName(user.getLastName());
            dto.setRole(user.getRole());
            dto.setNumber(user.getNumber());
            dto.setId(user.getId());
            usersDtos.add(dto);
        }
        return usersDtos;

    }

    public UserEntity getUserById(Long id){
        return userRepository.findById(id).orElse(null);
    }

    public UserEntity createUser(UserEntity user){
        return userRepository.save( user);
    }

    public List<UserEntity> getByName(String name){
        return userRepository.findByUserName(name);
    }

    public void deleteUser(Long id){
        userRepository.deleteById(id);
    }

    protected UserEntity updateUser(UserEntity userEntity){
        return userRepository.save(userEntity);
    }

    public UserEntity updateUser(Long id, UserDto dto) {
        UserEntity user = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
        user.setUserName(dto.getUserName());
        user.setLastName(dto.getLastName());
        user.setNumber(dto.getNumber());
        user.setRole(dto.getRole());
        return userRepository.save(user);
    }

    public void deleteByName(String name){
        List<UserEntity> users = userRepository.findByUserName(name);
        for (UserEntity user : users) {
            userRepository.delete(user);
        }
    }

}
