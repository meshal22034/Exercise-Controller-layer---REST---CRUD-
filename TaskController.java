package org.example.tasks.Controller;

import org.example.tasks.Api.ApiResponse;
import org.example.tasks.Model.Task;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/task")
public class TaskController {
    ArrayList<Task> tasks = new ArrayList<>();

    @GetMapping("/get")
    public ArrayList<Task> getTasks() {
        return tasks;
    }

    @PostMapping("/add")
    public ApiResponse add(@RequestBody Task task) {
        tasks.add(task);
        System.out.println("task = " + task);
        return new ApiResponse("Task added successfully");
    }

    @PutMapping("/update/{index}")
    public ApiResponse update(@PathVariable int index, @RequestBody Task task) {

        tasks.set(index, task);

        return new ApiResponse("Task updated successfully");
    }

    @DeleteMapping("/delete/{index}")
    public ApiResponse delete(@PathVariable int index) {
        tasks.remove(index);
        return new ApiResponse("Task deleted successfully");
    }

    @PutMapping("/put/status/{index}")
    public ApiResponse updStatus(@PathVariable int index, @RequestBody boolean status) {
        Task t = tasks.get(index);
        t.setStatus(status);
        return new ApiResponse("Task status updated successfully");
    }

    @GetMapping("/search/{title}")
    public Task getTaskByTitle(@PathVariable String title) {
        for (Task t : tasks) {
            if (t.getTitle().equalsIgnoreCase(title)) {
                return t;
            }
        }
        return null;
    }

}
