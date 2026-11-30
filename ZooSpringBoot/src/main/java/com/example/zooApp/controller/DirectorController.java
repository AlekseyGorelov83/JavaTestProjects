package com.example.zooApp.controller;

import com.example.zooApp.model.*;
import com.example.zooApp.service.DirectorService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/director")
public class DirectorController {
    private final DirectorService directorService;

    public DirectorController(DirectorService directorService) {
        this.directorService = directorService;
    }

    @PostMapping("/buy/zebra")
    public String buyZebra(@RequestBody Zebra zebra) {
        directorService.buyZebra(zebra);
        return "Зебра " + zebra.getName() + " успешно куплена";
    }


    @PostMapping("/buy/elephant")
    public String buyElephant(@RequestBody Elephant elephant) {
        directorService.buyElephant(elephant);
        return "Слон " + elephant.getName() + " успешно куплен";
    }

    @PostMapping("/buy/giraffe")
    public String buyGiraffe(@RequestBody Giraffe giraffe) {
        directorService.buyGiraffe(giraffe);
        return "Жираф " + giraffe.getName() + " успешно куплен";
    }

    @PostMapping("/buy/hippo")
    public String buyHippo(@RequestBody Hippo hippo) {
        directorService.buyHippo(hippo);
        return "Бегемот " + hippo.getName() + " успешно куплен";
    }

    @PostMapping("/buy/lion")
    public String buyLion(@RequestBody Lion lion) {
        directorService.buyLion(lion);
        return "Лев " + lion.getName() + " успешно куплен";
    }

    @PostMapping("/sell/zebra")
    public String sellZebra(@RequestBody Zebra zebra) {
        directorService.sellZebra(zebra);
        return "Зебра " + zebra.getName() + " успешно продана";
    }


    @PostMapping("/sell/elephant")
    public String sellElephant(@RequestBody Elephant elephant) {
        directorService.sellElephant(elephant);
        return "Слон " + elephant.getName() + " успешно продан";
    }

    @PostMapping("/sell/giraffe")
    public String sellGiraffe(@RequestBody Giraffe giraffe) {
        directorService.sellGiraffe(giraffe);
        return "Жираф " + giraffe.getName() + " успешно продан";
    }

    @PostMapping("/sell/hippo")
    public String sellHippo(@RequestBody Hippo hippo) {
        directorService.sellHippo(hippo);
        return "Бегемот " + hippo.getName() + " успешно продан";
    }

    @PostMapping("/sell/lion")
    public String sellLion(@RequestBody Lion lion) {
        directorService.sellLion(lion);
        return "Лев " + lion.getName() + " успешно продан";
    }
}
