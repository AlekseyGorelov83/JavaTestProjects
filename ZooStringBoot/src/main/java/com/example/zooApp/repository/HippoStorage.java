package com.example.zooApp.repository;

import com.example.zooApp.model.Hippo;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class HippoStorage {
    List<Hippo> hippoList = new ArrayList<>();


    public boolean isFindByName(String name) {
        if (name == null) {
            return false;
        } else {
            for (Hippo hippo : hippoList) {
                if (name.equalsIgnoreCase(hippo.getName())) {
                    return true;
                }
            }
        }
        return false;
    }

    public void addAnimal(Hippo hippo) {
        if (isFindByName(hippo.getName()) == true){
            throw new IllegalArgumentException("Бегемот с таким именем уже есть");
        } else {
            hippoList.add(hippo);
        }
    }

    public void deleteAnimal(Hippo hippo){
        if(!isFindByName(hippo.getName())){
            throw new IllegalArgumentException("Бегемота с таким именем нет в списке");
        }else {
            hippoList.removeIf(hippo1 -> hippo1.getName().equalsIgnoreCase(hippo.getName()));
        }
    }
}
