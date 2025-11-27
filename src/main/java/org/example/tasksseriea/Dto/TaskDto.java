package org.example.tasksseriea.Dto;


import lombok.*;
import org.example.tasksseriea.Enum.Priority;
import org.example.tasksseriea.Enum.Status;

import java.util.Date;

@Data
@Getter
@Setter

public class TaskDto {

    private String title;
    private String beschreibung;
    private Date faelligkeitsdatum;
    private Priority priority;
    private Status status;
}
