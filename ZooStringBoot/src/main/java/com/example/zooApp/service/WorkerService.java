package com.example.zooApp.service;

import com.example.zooApp.model.*;
import com.example.zooApp.repository.*;
import org.springframework.stereotype.Service;

@Service
public class WorkerService {
    private ZebraStorage zebraStorage;
    private ElephantStorage elephantStorage;
    private GiraffeStorage giraffeStorage;
    private LionStorage lionStorage;
    private HippoStorage hippoStorage;
    private Worker worker;

    public WorkerService(ZebraStorage zebraStorage,
                         ElephantStorage elephantStorage,
                         GiraffeStorage giraffeStorage,
                         LionStorage lionStorage,
                         HippoStorage hippoStorage) {
        this.zebraStorage = zebraStorage;
        this.elephantStorage = elephantStorage;
        this.giraffeStorage = giraffeStorage;
        this.lionStorage = lionStorage;
        this.hippoStorage = hippoStorage;
        this.worker = new Worker("Сотрудник");
    }

    public void feedZebra(Zebra zebra) {
        if (zebra == null) {
            throw new IllegalArgumentException("Зебры нет");
        }

        if (!zebraStorage.isFindByName(zebra.getName())) {
            throw new IllegalArgumentException("Такой зебры нет в списке");
        }

        if (zebra.getHunger() > 30) {
            throw new IllegalArgumentException("Зебра не голодна");
        }
        zebra.setHunger(100);
    }

    public void feedElephant(Elephant elephant) {
        if (elephant == null) {
            throw new IllegalArgumentException("Слона нет");
        }

        if (!elephantStorage.isFindByName(elephant.getName())) {
            throw new IllegalArgumentException("Такого слона нет в списке");
        }

        if (elephant.getHunger() > 30) {
            throw new IllegalArgumentException("Слон не голоден");
        }
        elephant.setHunger(100);
    }

    public void feedGiraffe(Giraffe giraffe) {
        if (giraffe == null) {
            throw new IllegalArgumentException("Жирафа нет");
        }
        if (!giraffeStorage.isFindByName(giraffe.getName())) {
            throw new IllegalArgumentException("Такого жирафа нет в списке");
        }
        if (giraffe.getHunger() > 30) {
            throw new IllegalArgumentException("Жираф не голоден");
        }
        giraffe.setHunger(100);
    }

    public void feedHippo(Hippo hippo) {
        if (hippo == null) {
            throw new IllegalArgumentException("Бегемота нет");
        }
        if (!hippoStorage.isFindByName(hippo.getName())) {
            throw new IllegalArgumentException("Такого бегемота нет в списке");
        }
        if (hippo.getHunger() > 30) {
            throw new IllegalArgumentException("Бегемот не голоден");
        }
        hippo.setHunger(100);
    }

    public void feedLion(Lion lion) {
        if (lion == null) {
            throw new IllegalArgumentException("Льва нет");
        }
        if (!lionStorage.isFindByName(lion.getName())) {
            throw new IllegalArgumentException("Такого льва нет в списке");
        }
        if (lion.getHunger() > 30) {
            throw new IllegalArgumentException("Лев не голоден");
        }
        lion.setHunger(100);
    }

    public void treatZebra(Zebra zebra) {
        if (zebra == null) {
            throw new IllegalArgumentException("Зебры нет");
        }
        if (!zebraStorage.isFindByName(zebra.getName())) {
            throw new IllegalArgumentException("Такой зебры нет в списке");
        }
        if (zebra.getHealth() > 50) {
            throw new IllegalArgumentException("Зебра не больна");
        }
        zebra.setHealth(100);
    }

    public void treatElephant(Elephant elephant) {
        if (elephant == null) {
            throw new IllegalArgumentException("Слона нет");
        }
        if (!elephantStorage.isFindByName(elephant.getName())) {
            throw new IllegalArgumentException("Такого слона нет в списке");
        }
        if (elephant.getHealth() > 50) {
            throw new IllegalArgumentException("Слон не болен");
        }
        elephant.setHealth(100);
    }

    public void treatGiraffe(Giraffe giraffe) {
        if (giraffe == null) {
            throw new IllegalArgumentException("Жирафа нет");
        }
        if (!giraffeStorage.isFindByName(giraffe.getName())) {
            throw new IllegalArgumentException("Такого жирафа нет в списке");
        }
        if (giraffe.getHealth() > 50) {
            throw new IllegalArgumentException("Жираф не болен");
        }
        giraffe.setHealth(100);
    }

    public void treatHippo(Hippo hippo) {
        if (hippo == null) {
            throw new IllegalArgumentException("Бегемота нет");
        }
        if (!hippoStorage.isFindByName(hippo.getName())) {
            throw new IllegalArgumentException("Такого бегемота нет в списке");
        }
        if (hippo.getHealth() > 50) {
            throw new IllegalArgumentException("Бегемот не болен");
        }
        hippo.setHealth(100);
    }

    public void treatLion(Lion lion) {
        if (lion == null) {
            throw new IllegalArgumentException("Льва нет");
        }
        if (!lionStorage.isFindByName(lion.getName())) {
            throw new IllegalArgumentException("Такого льва нет в списке");
        }
        if (lion.getHealth() > 50) {
            throw new IllegalArgumentException("Лев не болен");
        }
        lion.setHealth(100);
    }
}
