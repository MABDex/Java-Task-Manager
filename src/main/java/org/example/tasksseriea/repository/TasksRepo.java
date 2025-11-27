package org.example.tasksseriea.repository;

import org.example.tasksseriea.Enum.Status;
import org.example.tasksseriea.entities.Tasks;
import org.springframework.data.jpa.repository.JpaRepository;


import java.util.Date;
import java.util.List;

public interface TasksRepo extends JpaRepository<Tasks, String> {

    List<Tasks> findByStatus(Status status);
    List<Tasks> findAllByOrderByPriorityAscFaelligkeitsdatumAsc();
    List<Tasks> findByFaelligkeitsdatum (Date faelligkeitsdatum);


}
