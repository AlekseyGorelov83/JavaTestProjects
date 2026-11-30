package com.example.zooApp.controller;


import com.example.zooApp.model.*;
import com.example.zooApp.service.WorkerService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/worker")
public class WorkerController {

    private final WorkerService workerService;

    public WorkerController(WorkerService workerService) {
        this.workerService = workerService;
    }
    @PostMapping("/feed/zebra")
    public String feedZebra(@RequestBody Zebra zebra){
        workerService.feedZebra(zebra);
        return "Зебра " + zebra.getName() + " сыта";
    }
    @PostMapping("/feed/elephant")
    public String feedElephant(@RequestBody Elephant elephant) {
        workerService.feedElephant(elephant);
       return "Слон " + elephant.getName() + " сыт";
    }
    @PostMapping("/feed/giraffe")
    public String feedGiraffe(@RequestBody Giraffe giraffe) {
        workerService.feedGiraffe(giraffe);
        return "Жираф " + giraffe.getName() + " сыт";
    }
    @PostMapping("/feed/hippo")
    public String feedHippo(@RequestBody Hippo hippo) {
        workerService.feedHippo(hippo);
        return "Бегемот " + hippo.getName() + " сыт";
    }
    @PostMapping("/feed/lion")
    public String feedLion(@RequestBody Lion lion) {
        workerService.feedLion(lion);
        return "Лев " + lion.getName() + " сыт";
    }
    @PostMapping("/treat/zebra")
    public String treatZebra(@RequestBody Zebra zebra) {
        workerService.treatZebra(zebra);
        return "Зебра " + zebra.getName() + " здорова";
    }
    @PostMapping("/treat/elephant")
    public String treatElephant(@RequestBody Elephant elephant) {
        workerService.treatElephant(elephant);
        return "Слон " + elephant.getName() + " здоров";
    }
    @PostMapping("/treat/giraffe")
    public String treatGiraffe(@RequestBody Giraffe giraffe) {
        workerService.treatGiraffe(giraffe);
        return "Жираф " + giraffe.getName() + " здоров";
    }
    @PostMapping("/treat/hippo")
    public String treatHippo(@RequestBody Hippo hippo) {
        workerService.treatHippo(hippo);
        return "Бегемот " + hippo.getName() + " здоров";
    }
    @PostMapping("/treat/lion")
    public String treatLion(@RequestBody Lion lion) {
        workerService.treatLion(lion);
        return "Лев " + lion.getName() + " здоров";
    }
}
