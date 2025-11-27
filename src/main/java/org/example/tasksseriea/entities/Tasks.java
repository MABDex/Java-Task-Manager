package org.example.tasksseriea.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.tasksseriea.Enum.Priority;
import org.example.tasksseriea.Enum.Status;

import java.util.Date;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Tasks {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id ;

    private String title;
    private String beschreibung;

    @Temporal(TemporalType.DATE)
    private Date faelligkeitsdatum;

    @Enumerated(EnumType.ORDINAL)
    private Priority priority;

    @Enumerated(EnumType.ORDINAL)
    private Status status;





}
