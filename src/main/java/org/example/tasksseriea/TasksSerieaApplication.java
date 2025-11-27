package org.example.tasksseriea;

import org.example.tasksseriea.entities.Tasks;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.example.tasksseriea.repository.TasksRepo;
import org.example.tasksseriea.Enum.Priority;
import org.example.tasksseriea.Enum.Status;
import org.springframework.scheduling.annotation.EnableScheduling;

import java.util.Date;

@SpringBootApplication
@EnableScheduling
public class TasksSerieaApplication {

    public static void main(String[] args) {
        SpringApplication.run(TasksSerieaApplication.class, args);
    }


   //@Bean
    CommandLineRunner commandLineRunner(TasksRepo tasksRepo){

        return args -> {

            tasksRepo.save(new Tasks(null,
                    "Arzttermin",
                    "Routineuntersuchung beim Hausarzt",
                    new Date(),
                    Priority.MEDIUM,
                    Status.OPEN));

            tasksRepo.save(new Tasks(
                    null,
                    "BWL Studieren",
                    "Rechnungwesen Kapitel 1",
                    new Date (),
                    Priority.LOW,
                    Status.OPEN
            ));

            tasksRepo.save(new Tasks(
                    null,
                    "Sport machen",
                    "1 Stunde Laufen",
                    new Date(),
                    Priority.MEDIUM,
                    Status.DONE
            ));

            tasksRepo.findAll().forEach(
                t-> {
                    System.out.println(t.getTitle());
                });
            };

        };

   }





