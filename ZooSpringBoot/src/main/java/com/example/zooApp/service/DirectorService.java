package com.example.zooApp.service;

import com.example.zooApp.model.*;
import com.example.zooApp.repository.*;
import org.springframework.stereotype.Service;

@Service
public class DirectorService {

    private  ZebraStorage zebraStorage;
    private  ElephantStorage elephantStorage;
    private GiraffeStorage giraffeStorage;
    private  LionStorage lionStorage;
    private  HippoStorage hippoStorage;
    private Director director;


    public DirectorService(ZebraStorage zebraStorage,
                           ElephantStorage elephantStorage,
                           GiraffeStorage giraffeStorage,
                           LionStorage lionStorage,
                           HippoStorage hippoStorage) {
        this.zebraStorage = zebraStorage;
        this.elephantStorage = elephantStorage;
        this.giraffeStorage = giraffeStorage;
        this.lionStorage = lionStorage;
        this.hippoStorage = hippoStorage;
        this.director = new Director("Главный директор", 100000);
    }

    public void buyZebra(Zebra zebra){
        if (zebra == null){
                throw new IllegalArgumentException("Зебры нет");
        }
        if (zebra.getPrice() <= 0){
            throw new IllegalArgumentException("Цена не может быть ноль или меньше нуля");
        }
        if (director.getMoney() < zebra.getPrice()){
            throw new IllegalArgumentException("Недостаточно средств!");
        }
        zebraStorage.addAnimal(zebra);
        director.setMoney(director.getMoney() - zebra.getPrice());
    }
    public void buyElephant(Elephant elephant){
        if (elephant == null){
            throw new IllegalArgumentException("Слона нет");
        }
        if (elephant.getPrice() <= 0){
            throw new IllegalArgumentException("Цена не может быть ноль или меньше нуля");
        }
        if (director.getMoney() < elephant.getPrice()){
            throw new IllegalArgumentException("Недостаточно средств!");
        }
        elephantStorage.addAnimal(elephant);
        director.setMoney(director.getMoney() - elephant.getPrice());
    }
    public void buyGiraffe(Giraffe giraffe){
        if (giraffe == null){
            throw new IllegalArgumentException("Жирафа нет");
        }
        if (giraffe.getPrice() <= 0){
            throw new IllegalArgumentException("Цена не может быть ноль или меньше нуля");
        }
        if (director.getMoney() < giraffe.getPrice()){
            throw new IllegalArgumentException("Недостаточно средств!");
        }
        giraffeStorage.addAnimal(giraffe);
        director.setMoney(director.getMoney() - giraffe.getPrice());
    }
    public void buyHippo(Hippo hippo){
        if (hippo == null){
            throw new IllegalArgumentException("Бегемота нет");
        }
        if (hippo.getPrice() <= 0){
            throw new IllegalArgumentException("Цена не может быть ноль или меньше нуля");
        }
        if (director.getMoney() < hippo.getPrice()){
            throw new IllegalArgumentException("Недостаточно средств!");
        }
        hippoStorage.addAnimal(hippo);
        director.setMoney(director.getMoney() - hippo.getPrice());
    }
    public void buyLion(Lion lion){
        if (lion == null){
            throw new IllegalArgumentException("Льва нет");
        }
        if (lion.getPrice() <= 0){
            throw new IllegalArgumentException("Цена не может быть ноль или меньше нуля");
        }
        if (director.getMoney() < lion.getPrice()){
            throw new IllegalArgumentException("Недостаточно средств!");
        }
        lionStorage.addAnimal(lion);
        director.setMoney(director.getMoney() - lion.getPrice());
    }
    public void sellZebra(Zebra zebra) {
        if ((zebra == null)) {
            throw new IllegalArgumentException("Зебра не передана");
        }
        if (!zebraStorage.isFindByName(zebra.getName())){
         throw new IllegalArgumentException("Такой зебры в списке нет");
        }
            zebraStorage.deleteAnimal(zebra);
            director.setMoney(director.getMoney() + zebra.getPrice());
    }

    public void sellElephant(Elephant elephant) {
        if ((elephant == null)) {
            throw new IllegalArgumentException("Слон не передан");
        }
        if (!elephantStorage.isFindByName(elephant.getName())){
            throw new IllegalArgumentException("Такого слона в списке нет");
        }
        elephantStorage.deleteAnimal(elephant);
        director.setMoney(director.getMoney() + elephant.getPrice());
    }

    public void sellGiraffe(Giraffe giraffe) {
        if ((giraffe == null)) {
            throw new IllegalArgumentException("Жираф не передан");
        }
        if (!giraffeStorage.isFindByName(giraffe.getName())){
            throw new IllegalArgumentException("Такого жирафа в списке нет");
        }
        giraffeStorage.deleteAnimal(giraffe);
        director.setMoney(director.getMoney() + giraffe.getPrice());
    }

    public void sellHippo(Hippo hippo) {
        if ((hippo == null)) {
            throw new IllegalArgumentException("Бегемот не передан");
        }
        if (!hippoStorage.isFindByName(hippo.getName())){
            throw new IllegalArgumentException("Такого бегемота в списке нет");
        }
        hippoStorage.deleteAnimal(hippo);
        director.setMoney(director.getMoney() + hippo.getPrice());
    }

    public void sellLion(Lion lion) {
        if ((lion == null)) {
            throw new IllegalArgumentException("Лев не передан");
        }
        if (!lionStorage.isFindByName(lion.getName())){
            throw new IllegalArgumentException("Такого льва в списке нет");
        }
        lionStorage.deleteAnimal(lion);
        director.setMoney(director.getMoney() + lion.getPrice());
    }

    public Double getDirectorMoney(){
        return director.getMoney();
    }
}
