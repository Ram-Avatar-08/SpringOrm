package com.ram.orm.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ram.orm.dto.InstructorResponseDto;
import com.ram.orm.services.InstructorDetailServices;

@RestController
@RequestMapping("/instructor-details")
public class InstructorDetailController {

    private final InstructorDetailServices instructorDetailServices;

    public InstructorDetailController(InstructorDetailServices instructorDetailServices){
        this.instructorDetailServices=instructorDetailServices;
    }

    @GetMapping("/{id}")
    public ResponseEntity<InstructorResponseDto> getInstructorDetail(@PathVariable("id") int id){
        InstructorResponseDto responseDto=instructorDetailServices.findInstructorDetailById(id);
        return ResponseEntity.ok().body(responseDto);
    }
    
}
