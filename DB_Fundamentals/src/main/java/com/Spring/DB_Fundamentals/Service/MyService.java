package com.Spring.DB_Fundamentals.Service;

import com.Spring.DB_Fundamentals.DTO.MyDto;
import com.Spring.DB_Fundamentals.Entity.MyEntity;
import com.Spring.DB_Fundamentals.Mapper.MyMapper;
import com.Spring.DB_Fundamentals.Repository.MyRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class MyService {

    @Autowired
    private MyRepo myRepo;

    @Autowired
    private MyMapper myMapper;

    public void addUsers(List<MyDto> myDto) {
        List<MyEntity> myEntity = myDto.stream().map(myDto1 -> myMapper.toEntity(myDto1)).collect(Collectors.toList());
//        List<MyEntity> myEntity = new ArrayList<>();
//        myEntity.add(myMapper.toEntity(myDto));
        myRepo.saveAll(myEntity);
    }

    public List<MyDto> getAll() {
       List<MyEntity> users = myRepo.findAll();
       List<MyDto> myDtos = new ArrayList<>();
        for (MyEntity i:users) {
             myDtos.add(myMapper.toDto(i));
        }
        return myDtos;

    }


    public List<MyDto> getByAgeAndAddress(int age, String address) {
        List<MyEntity> myEntity = myRepo.findByAgeAndAdress(age,address);
        List<MyDto> myDtos = new ArrayList<>();
        for (MyEntity i:myEntity) {
            myDtos.add(myMapper.toDto(i));
        }
        return myDtos;
    }

    public MyDto getUserByName(String name) {
        MyEntity myEntity = myRepo.findByName(name).orElseThrow(() -> new ResourceNotFoundException("User not found"));
        return myMapper.toDto(myEntity);

    }

    public MyDto updateAddress(int id, String address) {

        MyEntity myEntity = myRepo.findById(id).orElseThrow(()-> new ResourceNotFoundException("User with id not found"));
        myEntity.setAddress(address);
        myRepo.save(myEntity);

        MyDto user = myMapper.toDto(myEntity);
        return user;


    }

    public void deleteUser(int age) {

        myRepo.findByAgeGreaterThan(age);

    }

    public class ResourceNotFoundException extends RuntimeException{
        public ResourceNotFoundException(String message) {
            super(message);
        }
    }
}


