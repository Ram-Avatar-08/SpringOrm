package com.ram.orm.dto;

import org.springframework.stereotype.Component;

import com.ram.orm.model.Instructor;
import com.ram.orm.model.InstructorDetail;



@Component
public class InstructorMapper {

    public  Instructor toInstructor(InstructorRequestDto dto){
        Instructor instructor=new Instructor();
        instructor.setFirstName(dto.getFirstName());
        instructor.setLastName(dto.getLastName());
        instructor.setEmail(dto.getEmail());

        return instructor;
    }

    public  InstructorDetail toInstructorDetail(InstructorRequestDto dto){
        InstructorDetail instructorDetail=new InstructorDetail();
        instructorDetail.setYoutubeChannel(dto.getYoutubeChannel());
        instructorDetail.setHobby(dto.getHobby());

        return instructorDetail;
    } 

    public InstructorResponseDto toDto(Instructor instructor){
        InstructorResponseDto responseDto=new InstructorResponseDto();
        responseDto.setId(instructor.getId());
        responseDto.setFirstName(instructor.getFirstName());
        responseDto.setLastName(instructor.getLastName());
        responseDto.setEmail(instructor.getEmail());
        responseDto.setInstructorDetailId(instructor.getInstructorDetail().getId());
        responseDto.setYoutubeChannel(instructor.getInstructorDetail().getYoutubeChannel());
        responseDto.setHobby(instructor.getInstructorDetail().getHobby());

        return responseDto;
    } 

    public InstructorResponseDto toDto(InstructorDetail instructorDetail){
        InstructorResponseDto responseDto=new InstructorResponseDto();
        responseDto.setId(instructorDetail.getInstructor().getId());
        responseDto.setFirstName(instructorDetail.getInstructor().getFirstName());
        responseDto.setLastName(instructorDetail.getInstructor().getLastName());
        responseDto.setEmail(instructorDetail.getInstructor().getEmail());
        responseDto.setInstructorDetailId(instructorDetail.getId());
        responseDto.setYoutubeChannel(instructorDetail.getYoutubeChannel());
        responseDto.setHobby(instructorDetail.getHobby());


        return responseDto;

    }
    
}
