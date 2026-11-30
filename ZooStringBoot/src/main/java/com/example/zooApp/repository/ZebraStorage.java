package com.example.zooApp.repository;

import com.example.zooApp.model.Zebra;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class ZebraStorage {
    List<Zebra> zebraList = new ArrayList<>();

    public boolean isFindByName(String name) {
        if (name == null) {
            return false;
        } else {
            for (Zebra zebra : zebraList) {
                if (name.equalsIgnoreCase(zebra.getName())) {
                    return true;
                }
            }
        }
        return false;
    }

    public void addAnimal(Zebra zebra) {
        if (isFindByName(zebra.getName()) == true){
            throw new IllegalArgumentException("Зебра с таким именем уже есть");
        } else {
            zebraList.add(zebra);
        }
    }

    public void deleteAnimal(Zebra zebra){
        if(!isFindByName(zebra.getName())){
            throw new IllegalArgumentException("Зебры с таким именем нет в списке");
        }else {
            zebraList.removeIf(zebra1 -> zebra1.getName().equalsIgnoreCase(zebra.getName()));
        }
    }
}
