package com.todoApp.to_do_app.payloads;

public class TaskDTO {
    private Long taskId;
    private String taskName;
    private Boolean status;

    public TaskDTO() {
    }

    public TaskDTO(Long taskId, String taskName, Boolean status) {
        this.taskId = taskId;
        this.taskName = taskName;
        this.status = status;
    }

    public Long getTaskId() {
        return taskId;
    }

    public void setTaskId(Long taskId) {
        this.taskId = taskId;
    }

    public String getTaskName() {
        return taskName;
    }

    public void setTaskName(String taskName) {
        this.taskName = taskName;
    }

    public Boolean getStatus() {
        return status;
    }

    public void setStatus(Boolean status) {
        this.status = status;
    }
}
