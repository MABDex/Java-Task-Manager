package org.example.tasksseriea.Web;



import org.example.tasksseriea.Dto.TaskDto;
import org.example.tasksseriea.Enum.Status;
import org.example.tasksseriea.Service.TaskService;
import org.example.tasksseriea.entities.Tasks;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class TasksContoller {

    private TaskService taskService;

    public TasksContoller( TaskService taskService){
        this.taskService = taskService;
    }


    @PostMapping("/saveTask")
    public TaskDto createTask(@RequestBody TaskDto taskdto) {
        return taskService.saveTask(taskdto);
    }

    @PostMapping("/saveTaskOhneMap")
    public Tasks createTask(@RequestBody Tasks task) {
        return taskService.saveTaskOhnemap(task);
    }

    @GetMapping
    public List<TaskDto> getAllTasks() {
        return taskService.getAllTasks();
    }


    @GetMapping("/status/{status}")
    public List<Tasks> getTasksByStatus(@PathVariable Status status) {
        return taskService.getTasksByStatus(status);
    }


    @GetMapping("/sorted")
    public List<Tasks> getTasksSorted() {
        return taskService.getTasksSorted();
    }


    @PutMapping("/updateTask/{id}")
    public Tasks updateTask(@PathVariable String id, @RequestBody Tasks updated) throws Exception {
        return taskService.updateTask(id, updated);
    }


    @DeleteMapping("/delete/{id}")
    public void deleteTask(@PathVariable String id) throws Exception{
        taskService.deleteTask(id);
    }


    @GetMapping("/autocheck")
    @Scheduled(cron = "0 0 12 * * *")
    public List<Tasks> autoCheckTasks() {
        return taskService.autoCheckTasks();
    }




}
