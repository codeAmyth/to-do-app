package com.todoApp.to_do_app.controller;

import com.todoApp.to_do_app.model.Task;
import com.todoApp.to_do_app.payloads.TaskDTO;
import com.todoApp.to_do_app.payloads.TaskResponse;
import com.todoApp.to_do_app.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/todo")
public class TaskController {


    @Autowired
    private TaskService taskService;

   @PostMapping("/add")
    public ResponseEntity<TaskDTO> addNewTask(@RequestBody TaskDTO task) {
       TaskDTO newTask = taskService.addNewTask(task);
       return new ResponseEntity<>(newTask, HttpStatus.CREATED);
   }

   @GetMapping("/tasks")
   public ResponseEntity<TaskResponse> getAllTasks() {
       TaskResponse taskResponse = taskService.getAllTasks();
        return new ResponseEntity<>(taskResponse, HttpStatus.OK);
   }

   @DeleteMapping("/remove/byId/{task_id}")
    public ResponseEntity<TaskDTO> deleteTask(@PathVariable Long task_id) {
        TaskDTO deletedTask = taskService.deleteTask(task_id);
        return new ResponseEntity<>(deletedTask,HttpStatus.OK);
   }

    @DeleteMapping("/remove/byName/{taskName}")
    public ResponseEntity<TaskDTO> deleteTask(@PathVariable String taskName) {
        TaskDTO deleted = taskService.deleteTaskByName(taskName);
        return new ResponseEntity<>(deleted, HttpStatus.OK);
    }
   @PutMapping("/completed/{task_id}")
    public ResponseEntity<TaskDTO> taskCompleted(@PathVariable Long task_id) {
      TaskDTO completedTask =  taskService.taskCompleted(task_id);
       return new ResponseEntity<>(completedTask, HttpStatus.OK);
   }
}
