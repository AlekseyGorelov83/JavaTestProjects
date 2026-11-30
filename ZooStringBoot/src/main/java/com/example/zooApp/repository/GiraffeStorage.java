package com.example.zooApp.repository;

import com.example.zooApp.model.Giraffe;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class GiraffeStorage {
    List<Giraffe> giraffeList = new ArrayList<>();

    public boolean isFindByName(String name) {
        if (name == null) {
            return false;
        } else {
            for (Giraffe giraffe : giraffeList) {
                if (name.equalsIgnoreCase(giraffe.getName())) {
                    return true;
                }
            }
        }
        return false;
    }

    public void addAnimal(Giraffe giraffe) {
        if (isFindByName(giraffe.getName()) == true){
            throw new IllegalArgumentException("Жирафа с таким именем уже есть");
        } else {
            giraffeList.add(giraffe);
        }
    }

    public void deleteAnimal(Giraffe giraffe){
        if(!isFindByName(giraffe.getName())){
            throw new IllegalArgumentException("Жирафа с таким именем нет в списке");
        }else {
            giraffeList.removeIf(giraffe1 -> giraffe.getName().equalsIgnoreCase(giraffe.getName()));
        }
    }
}
