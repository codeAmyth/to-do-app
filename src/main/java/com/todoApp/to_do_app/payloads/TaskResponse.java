package com.todoApp.to_do_app.payloads;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;


public class TaskResponse {
    private List<TaskDTO> taskDTOList;

    public TaskResponse() {
    }

    public TaskResponse(List<TaskDTO> taskDTOList) {
        this.taskDTOList = taskDTOList;
    }

    public List<TaskDTO> getTaskDTOList() {
        return taskDTOList;
    }

    public void setTaskDTOList(List<TaskDTO> taskDTOList) {
        this.taskDTOList = taskDTOList;
    }
}
