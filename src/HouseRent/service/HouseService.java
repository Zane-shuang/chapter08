package HouseRent.service;

import HouseRent.domain.House;

/**
 * [业务层]
 * 定义House[],保存House对象
 * 1.响应HouseView调用
 * 2.完成对房屋的增删改查（crud）
 */

public class HouseService {
    private House[] houses;//保存House对象
    private int houseNums = 1 ;//记录当前有多少个房屋
    private int idCounter = 1;

    public HouseService(int size) {
        houses = new House[size];
        houses[0] = new House(1,"zane","123","拱墅区",2000,"未出租");
    }

    public House findById(int findId){
        for (int i = 0; i < houseNums; i++) {
            if(findId == houses[i].getId()){
                return houses[i];
            }
        }

        return null;
    }

    public boolean del(int delId){
        int index = -1;
        for (int i = 0; i < houseNums; i++) {
            if(delId == houses[i].getId()){
                index = i;
            }
        }
        if(index == -1){
            return false;
        }
        for(int i = index ; i < houseNums - 1 ; i++){
            houses[i] = houses[i+1];
        }
        houses[--houseNums] = null;
        return true;
    }

    public boolean add(House newHouse) {
        if(houseNums == houses.length) {
            System.out.println("数组已满，无法添加！");
            return false;
        }
        houses[houseNums++] = newHouse;
        newHouse.setId(++idCounter);
        return true;
    }

    public House[] list(){
        return houses;
    }
}
