package com.furniture.user.service;

import com.furniture.user.entity.AddressEntity;
import com.furniture.user.entity.UserEntity;
import com.furniture.user.model.User;
import com.furniture.user.repository.UserRepo;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.Random;

@Service
public class UserServiceImpl implements UserService{

    @Autowired
    private ModelMapper modelMapper;
    private final UserRepo userRepo;

    public UserServiceImpl(UserRepo userRepo) {
        this.userRepo = userRepo;
    }

    @Override
    public User createUser(User user) {

        Random random = new Random();
        long userId = random.nextLong(1000,9999);

        UserEntity userEntity = new UserEntity();
        AddressEntity address = getAddressEntity(user);
        userEntity.setUserId(userId);
        userEntity.setName(user.getName());
        userEntity.setEmail(user.getEmail());
        userEntity.setAddressEntity(address);
        userEntity.setMobileNumber(user.getMobileNumber());
        userEntity.setGender(user.getGender());
        userRepo.save(userEntity);

        return modelMapper.map(userEntity, User.class);
    }

    @Override
    public User getUser(long userId) {

        UserEntity userEntity= userRepo.findById(userId).orElseThrow(() -> new RuntimeException("userId not found"));
        return modelMapper.map(userEntity, User.class);
        //return null;
    }

    @Override
    public User editUser(User user, long userId) {

        UserEntity userEntity = userRepo.findById(userId).orElseThrow(() -> new RuntimeException("userId is not present"));

        userEntity.setName(user.getName().equals(userEntity.getName()) || user.getName().isEmpty() || Objects.isNull(user.getName()) ?
                userEntity.getName() : user.getName());

        userEntity.setEmail(user.getEmail().equals(userEntity.getEmail()) || user.getEmail().isEmpty() || Objects.isNull(user.getEmail()) ?
                userEntity.getEmail() : user.getEmail());

        userEntity.setMobileNumber(user.getMobileNumber() == 0 ||  Objects.isNull(user.getName()) ?
                userEntity.getMobileNumber() : user.getMobileNumber());

        userEntity.setGender(user.getGender().equals(userEntity.getGender()) || user.getGender().isEmpty() || Objects.isNull(user.getGender()) ?
                userEntity.getGender() : user.getGender());

        userEntity.setAddressEntity(user.getAddress().equals(userEntity.getAddressEntity()) || Objects.isNull(user.getAddress()) ?
                userEntity.getAddressEntity() : getAddressEntity(user));

        //modelMapper.map(user, userEntity);
        userRepo.save(userEntity);
        return modelMapper.map(userEntity, User.class);
    }

    @Override
    public String deleteUser(long userId) {

       if (userRepo.existsById(userId)){
                userRepo.deleteById(userId);
                return "User has deleted successfully";
        }else {
           throw new RuntimeException("user not available");
       }
    }

    @Override
    public List<User> getAllUser() {
        List<UserEntity> userList = userRepo.findAll();
        return userList.stream().map(entity -> modelMapper.map(entity, User.class)).toList();
    }

    private static AddressEntity getAddressEntity(User user) {
        AddressEntity address = new AddressEntity();
        address.setStreetName(user.getAddress().getStreetName());
        address.setStreetNo(user.getAddress().getStreetNo());
        address.setVillageOrTown(user.getAddress().getVillageOrTown());
        address.setPostOffice(user.getAddress().getPostOffice());
        address.setPoliceStation(user.getAddress().getPoliceStation());
        address.setDistrict(user.getAddress().getDistrict());
        address.setState(user.getAddress().getState());
        address.setPinCode(user.getAddress().getPinCode());
        return address;
    }

//    private static AddressEntity mapEntityToModel(User user) {
//        AddressEntity address = new AddressEntity();
//        address.setStreetName(user.getAddress().getStreetName());
//        address.setStreetNo(user.getAddress().getStreetNo());
//        address.setVillageOrTown(user.getAddress().getVillageOrTown());
//        address.setPostOffice(user.getAddress().getPostOffice());
//        address.setPoliceStation(user.getAddress().getPoliceStation());
//        address.setDistrict(user.getAddress().getDistrict());
//        address.setState(user.getAddress().getState());
//        address.setPinCode(user.getAddress().getPinCode());
//        return address;
//    }
}
