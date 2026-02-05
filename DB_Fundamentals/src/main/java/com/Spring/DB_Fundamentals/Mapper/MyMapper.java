package com.Spring.DB_Fundamentals.Mapper;

import com.Spring.DB_Fundamentals.DTO.MyDto;
import com.Spring.DB_Fundamentals.Entity.MyEntity;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class MyMapper {


    private final ModelMapper modelMapper;


    public MyMapper(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }
//
//    public MyMapper() {
//    }

    public MyEntity toEntity(MyDto myDto){
        return modelMapper.map(myDto,MyEntity.class);
    }

    public MyDto toDto(MyEntity myEntity){
        return modelMapper.map(myEntity,MyDto.class);
    }

}
