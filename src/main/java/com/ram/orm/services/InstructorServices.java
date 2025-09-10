package com.ram.orm.services;


import org.springframework.stereotype.Service;

import com.ram.orm.dto.InstructorMapper;
import com.ram.orm.dto.InstructorRequestDto;
import com.ram.orm.dto.InstructorResponseDto;
import com.ram.orm.exception.InstructorNotFoundException;
import com.ram.orm.model.Instructor;
import com.ram.orm.model.InstructorDetail;
import com.ram.orm.repository.InstructorRepository;

@Service
public class InstructorServices {

    private InstructorMapper mapper;
    private InstructorRepository instructorRepository;

  
    public InstructorServices(InstructorMapper mapper,InstructorRepository instructorRepository){
        this.mapper=mapper;
        this.instructorRepository=instructorRepository;
    }
    
    public InstructorResponseDto createInstructor(InstructorRequestDto instructorRequestDto){
        Instructor instructor=mapper.toInstructor(instructorRequestDto);
        InstructorDetail instructorDetail=mapper.toInstructorDetail(instructorRequestDto);
        instructor.setInstructorDetail(instructorDetail);

        Instructor saveInstructor=instructorRepository.save(instructor);

        return mapper.toDto(saveInstructor);



        

    }

    public InstructorResponseDto getInstructorById(int id){
        Instructor instructor=instructorRepository.findById(id).orElseThrow(()->new InstructorNotFoundException("The Instructor with input id is not present"));
        return mapper.toDto(instructor);
    }

    public void deleteInstructorById(int id){
        instructorRepository.findById(id).orElseThrow(()-> new InstructorNotFoundException("Instructor is not found"));
        instructorRepository.deleteById(id);

    }
}
