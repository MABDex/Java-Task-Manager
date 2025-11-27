package org.example.tasksseriea.serviceTest;

import org.example.tasksseriea.Dto.TaskDto;
import org.example.tasksseriea.Enum.Priority;
import org.example.tasksseriea.Enum.Status;
import org.example.tasksseriea.Mappers.TasksMaper;
import org.example.tasksseriea.Service.TaskServiceImpl;
import org.example.tasksseriea.entities.Tasks;
import org.example.tasksseriea.repository.TasksRepo;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@ExtendWith(MockitoExtension.class)
public class TaskServiceTest {

    @Mock
    TasksRepo tasksRepo;

    @Mock
    TasksMaper tasksMaper;

    @InjectMocks
    TaskServiceImpl taskService;

    @Test
    void saveTaskShoudAddTaskSuccessfully() {
        Tasks t1 = new Tasks("1",
                "Arzttermin",
                "Routineuntersuchung beim Hausarzt",
                new Date(),
                Priority.MEDIUM,
                Status.OPEN);

        Mockito.when(tasksRepo.save(t1)).thenReturn(t1);
        Tasks added = taskService.saveTaskOhnemap(t1);

        Assertions.assertEquals(t1.getId(), added.getId());

    }
    @Test
    void updateTaskShouldUpdateSuccessfully() throws Exception {

        Tasks existing = new Tasks("1",
                "Foot-Ball",
                "Smart Arena",
                new Date(),
                Priority.LOW,
                Status.OPEN);

        Mockito.when(tasksRepo.findById("1"))
                .thenReturn(java.util.Optional.of(existing));
        Mockito.when(tasksRepo.save(existing)).thenReturn(existing);

        Tasks updated = new Tasks("1",
                "Foot-Ball",
                "Allianz Arena",
                new Date(),
                Priority.LOW,
                Status.DONE);

        Tasks result = taskService.updateTask("1", updated);

        Assertions.assertEquals("Allianz Arena", result.getBeschreibung());

    }

    @Test
    void deleteTaskShouldDeleteSuccessfully() throws Exception {
        String id = "1";
        Tasks existing = new Tasks(id,
                "Foot-Ball",
                "Smart Arena",
                new Date(),
                Priority.LOW,
                Status.OPEN);

        Mockito.when(tasksRepo.findById(id)).thenReturn(Optional.of(existing));
        taskService.deleteTask(id);
        Mockito.verify(tasksRepo, Mockito.times(1)).deleteById(id);
    }

    @Test
    void getAllTasksShouldReturnAllTasks() {
        String id = "1";
        String id2 = "2";

        Tasks t1 = new Tasks(id,
                "Task-1",
                "Smart Arena",
                new Date(),
                Priority.LOW,
                Status.OPEN);

        Tasks t2 = new Tasks(id2,
                "Task 2",
                "Allinaz Arena",
                new Date(),
                Priority.HIGH,
                Status.DONE);

        List<Tasks> tasks = Arrays.asList(t1, t2);
        Mockito.when(tasksRepo.findAll()).thenReturn(tasks);

        TaskDto dto1 = new TaskDto();
        dto1.setTitle("Task 1");

        TaskDto dto2 = new TaskDto();
        dto2.setTitle("Task 2");

        Mockito.when(tasksMaper.tasksToTaskDto(t1)).thenReturn(dto1);
        Mockito.when(tasksMaper.tasksToTaskDto(t2)).thenReturn(dto2);

        List<TaskDto> taskDtos = taskService.getAllTasks();
        Assertions.assertEquals("Task 1", taskDtos.get(0).getTitle());

    }


    @Test
    void getTasksByStatusShouldReturnTasksByStatus() {
        String id = "1";
        Tasks t1 = new Tasks(id,
                "Foot-Ball",
                "Smart Arena",
                new Date(),
                Priority.LOW,
                Status.OPEN);

        List<Tasks> tasks = List.of(t1);
        Mockito.when(tasksRepo.findByStatus(Status.OPEN)).thenReturn(tasks);

        List<Tasks> res = taskService.getTasksByStatus(Status.OPEN);
        Assertions.assertEquals(1, res.size());
        Assertions.assertEquals(Status.OPEN, res.get(0).getStatus());

    }

    @Test
    void autoCheckTasksShouldCallRepo() {
        Mockito.when(tasksRepo.findByFaelligkeitsdatum(Mockito.any(Date.class)))
                .thenReturn(List.of());

        taskService.autoCheckTasks();

        Mockito.verify(tasksRepo).findByFaelligkeitsdatum(Mockito.any(Date.class));
    }






}
