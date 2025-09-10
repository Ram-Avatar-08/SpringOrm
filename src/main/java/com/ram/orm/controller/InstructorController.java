package com.ram.orm.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ram.orm.dto.InstructorRequestDto;
import com.ram.orm.dto.InstructorResponseDto;
import com.ram.orm.services.InstructorServices;

@RestController
@RequestMapping("/instructors")
public class InstructorController {

    private final InstructorServices instructorServices;

    public InstructorController(InstructorServices instructorServices){
        this.instructorServices=instructorServices;
    }

    @PostMapping
    public ResponseEntity<InstructorResponseDto> addInstructor(@RequestBody InstructorRequestDto instructor){
        InstructorResponseDto response= instructorServices.createInstructor(instructor);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{id}") 
    ResponseEntity<InstructorResponseDto> getInstructor(@PathVariable("id") Integer id){
        InstructorResponseDto response=instructorServices.getInstructorById(id);

        return ResponseEntity.ok().body(response);
    }
   
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteInstructor(@PathVariable("id") Integer id){

        instructorServices.deleteInstructorById(id);
        return ResponseEntity.ok().body("Deleted Successfully");

    }
}
