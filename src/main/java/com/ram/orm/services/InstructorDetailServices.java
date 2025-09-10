package com.ram.orm.services;


import org.springframework.stereotype.Service;

import com.ram.orm.dto.InstructorMapper;
import com.ram.orm.dto.InstructorResponseDto;
import com.ram.orm.exception.InstructorNotFoundException;
import com.ram.orm.model.InstructorDetail;
import com.ram.orm.repository.InstructorDetailRepository;

@Service
public class InstructorDetailServices {
    private final InstructorDetailRepository instructorDetailRepository;
    private final InstructorMapper mapper;

    public InstructorDetailServices(InstructorDetailRepository instructorDetailRepository,InstructorMapper mapper){
        this.mapper=mapper;
        this.instructorDetailRepository=instructorDetailRepository;
    }

    public InstructorResponseDto findInstructorDetailById(int id){
        InstructorDetail instructorDetail=instructorDetailRepository.findById(id).orElseThrow(()->new InstructorNotFoundException("The instructor Detail is not present"));
        return mapper.toDto(instructorDetail);
    }

}
