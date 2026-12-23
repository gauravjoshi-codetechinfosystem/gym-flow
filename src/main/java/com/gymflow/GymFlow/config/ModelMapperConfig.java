package com.gymflow.GymFlow.config;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.gymflow.GymFlow.dto.MemberResponse;
import com.gymflow.GymFlow.entity.Member;

@Configuration
public class ModelMapperConfig {


    @Bean
    public ModelMapper modelMapper() {

        ModelMapper modelMapper = new ModelMapper();
        modelMapper.typeMap(Member.class, MemberResponse.class)
            .addMapping(src -> src.getUser().getId(),
                    MemberResponse::setUserId)
            .addMapping(src -> src.getUser().getName(),
                    MemberResponse::setName)
            .addMapping(src -> src.getUser().getEmail(),
                    MemberResponse::setEmail)	
            .addMapping(src -> src.getUser().getPhone(),
                    MemberResponse::setPhone);
        return modelMapper;
    }
}
