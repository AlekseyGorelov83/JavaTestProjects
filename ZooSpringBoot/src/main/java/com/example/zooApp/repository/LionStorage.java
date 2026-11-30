package com.example.zooApp.repository;

import com.example.zooApp.model.Lion;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class LionStorage {
    List<Lion> lionList = new ArrayList<>();

    public boolean isFindByName(String name) {
        if (name == null) {
            return false;
        } else {
            for (Lion lion : lionList) {
                if (name.equalsIgnoreCase(lion.getName())) {
                    return true;
                }
            }
        }
        return false;
    }

    public void addAnimal(Lion lion) {
        if (isFindByName(lion.getName()) == true){
            throw new IllegalArgumentException("Лев с таким именем уже есть");
        } else {
            lionList.add(lion);
        }
    }

    public void deleteAnimal(Lion lion){
        if(!isFindByName(lion.getName())){
            throw new IllegalArgumentException("Льва с таким именем нет в списке");
        }else {
            lionList.removeIf(lion1 -> lion1.getName().equalsIgnoreCase(lion.getName()));
        }
    }
}
