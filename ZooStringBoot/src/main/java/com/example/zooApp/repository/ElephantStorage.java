package com.example.zooApp.repository;

import com.example.zooApp.model.Elephant;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class ElephantStorage {
    List<Elephant> elephantList = new ArrayList<>();

    public boolean isFindByName(String name) {
        if (name == null) {
            return false;
        } else {
            for (Elephant elephant : elephantList) {
                if (name.equalsIgnoreCase(elephant.getName())) {
                    return true;
                }
            }
        }
        return false;
    }

    public void addAnimal(Elephant elephant) {
        if (isFindByName(elephant.getName()) == true){
            throw new IllegalArgumentException("Слон с таким именем уже есть");
        } else {
            elephantList.add(elephant);
        }
    }

    public void deleteAnimal(Elephant elephant){
        if(!isFindByName(elephant.getName())){
            throw new IllegalArgumentException("Слона с таким именем нет в списке");
        }else {
            elephantList.removeIf(elephant1 -> elephant1.getName().equalsIgnoreCase(elephant.getName()));
        }
    }
}
