package org.example.tasksseriea.Mappers;

import org.example.tasksseriea.Dto.TaskDto;
import org.example.tasksseriea.entities.Tasks;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

@Service
public class TasksMaper {


    public TaskDto tasksToTaskDto(Tasks tasks){
        TaskDto taskDto = new TaskDto();
        BeanUtils.copyProperties(tasks, taskDto);
        return taskDto;
    }


    public Tasks taskDtoToTask(TaskDto taskDto) {
        Tasks task = new Tasks();
        BeanUtils.copyProperties(taskDto, task);
        return task;
    }

}
