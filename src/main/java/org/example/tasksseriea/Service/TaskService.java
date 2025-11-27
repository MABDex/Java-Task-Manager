package org.example.tasksseriea.Service;

import org.example.tasksseriea.Dto.TaskDto;
import org.example.tasksseriea.Enum.Status;
import org.example.tasksseriea.entities.Tasks;

import java.util.List;


public interface TaskService {


    TaskDto saveTask(TaskDto taskDto);
    Tasks saveTaskOhnemap(Tasks tasks);
    Tasks updateTask(String id ,Tasks task) throws Exception;
    void deleteTask(String id)  throws Exception;

    List<TaskDto> getAllTasks();
    List<Tasks> getTasksByStatus(Status status);
    List<Tasks> getTasksSorted();
    List<Tasks> autoCheckTasks();






}
