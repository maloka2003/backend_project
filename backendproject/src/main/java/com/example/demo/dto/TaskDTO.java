package com.example.demo.dto;

import lombok.Getter;
import lombok.Setter;

import java.sql.Date;

@Setter
@Getter
public class TaskDTO {
    private String Title;
    private String Description;
    private Status status;
    private Date dueDate;


}
