package org.example.tasksseriea.Service;


import org.example.tasksseriea.Dto.TaskDto;
import org.example.tasksseriea.Enum.Status;
import org.example.tasksseriea.Mappers.TasksMaper;
import org.example.tasksseriea.entities.Tasks;
import org.example.tasksseriea.repository.TasksRepo;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Service
@Transactional
public class  TaskServiceImpl implements TaskService {

    private TasksRepo tasksRepo;
    private TasksMaper tasksMaper;

    public TaskServiceImpl(TasksRepo tasksRepo , TasksMaper tasksMaper){
        this.tasksRepo = tasksRepo;
        this.tasksMaper = tasksMaper;
    }

    @Override
    public TaskDto saveTask(TaskDto taskDto) {
        Tasks entity = tasksMaper.taskDtoToTask(taskDto);
        Tasks saved = tasksRepo.save(entity);
        return tasksMaper.tasksToTaskDto(saved);
    }

    @Override
    public Tasks saveTaskOhnemap(Tasks tasks) {
        Tasks savedTask = tasksRepo.save(tasks);
        return savedTask;
    }


    @Override
    public Tasks updateTask(String id, Tasks updated) throws Exception{
        Tasks taskToUpdate = tasksRepo.findById(id).orElse(null);
        if (taskToUpdate == null){
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "This ID was not found"
            );
        }

        taskToUpdate.setTitle(updated.getTitle());
        taskToUpdate.setBeschreibung(updated.getBeschreibung());
        taskToUpdate.setFaelligkeitsdatum(updated.getFaelligkeitsdatum());
        taskToUpdate.setPriority(updated.getPriority());
        taskToUpdate.setStatus(updated.getStatus());

        tasksRepo.save(taskToUpdate);
        return taskToUpdate;
    }

    @Override
    public void deleteTask(String id) throws Exception {

        Tasks taskToDelete = tasksRepo.findById(id).orElse(null);
        if (taskToDelete == null){
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "This ID was not found"
            );
        }

        tasksRepo.deleteById(id);
    }

    @Override
    public List<TaskDto> getAllTasks() {
        List <Tasks> tasks = tasksRepo.findAll();
        List <TaskDto> taskdtos = new ArrayList<>();
        for (Tasks task : tasks){
            taskdtos.add(tasksMaper.tasksToTaskDto(task));
        }
        return taskdtos;
    }

    @Override
    public List<Tasks> getTasksByStatus(Status status) {
        return tasksRepo.findByStatus(status);
    }

    @Override
    public List<Tasks> getTasksSorted() {
        return tasksRepo.findAllByOrderByPriorityAscFaelligkeitsdatumAsc();
    }

    @Override
    public List<Tasks> autoCheckTasks() {

        Date heute = new Date();
        List<Tasks> tasks = tasksRepo.findByFaelligkeitsdatum(heute);

        if (tasks.isEmpty()) {
            System.out.println("Heute (" + heute + ") gibt es keine fälligen Aufgaben.");
        } else {
            for (Tasks task : tasks) {
                System.out.println("⚠️ Erinnerung: Die Aufgabe '"
                        + task.getTitle() + "' ist heute fällig!");
            }
        }

        return tasks;
    }
}
