package com.ram.orm.dto;

import lombok.Data;

@Data
public class InstructorResponseDto {
    private int id;
    private String firstName;
    private String lastName;
    private String email;
    private int instructorDetailId;
    private String youtubeChannel;
    private String hobby;
    
}
