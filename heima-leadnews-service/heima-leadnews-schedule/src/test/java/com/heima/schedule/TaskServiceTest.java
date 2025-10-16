package com.heima.schedule;

import com.heima.model.schedule.dtos.Task;
import com.heima.schedule.service.TaskService;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;
@SpringBootTest(classes=ScheduleApplication.class)
@RunWith(SpringRunner.class)
public class TaskServiceTest {

    @Autowired
    private TaskService taskService;

    @Test
    public void addTask(){
        Task task = new Task();
        task.setTaskType(100);
        task.setPriority(10);
        task.setParameters("task test".getBytes());
        task.setExecuteTime(new Date().getTime()+5000);
        long taskId=taskService.addTask(task);

        System.out.println(taskId);

    }


    @Test
    public void cancelTask(){
        taskService.cancelTask(1977922902797393922L);
    }

    @Test
    public void getTask(){
        taskService.poll(100,100);
    }




}