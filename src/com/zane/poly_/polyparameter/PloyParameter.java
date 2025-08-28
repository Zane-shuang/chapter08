package com.zane.poly_.polyparameter;

public class PloyParameter {
    public static void main(String[] args) {
        Worker zane = new Worker("zane", 20000);
        Manager ning = new Manager("Ning", 30000,200000);
        PloyParameter ployParameter = new PloyParameter();
        ployParameter.showEmpAnnual(zane);
        ployParameter.showEmpAnnual(ning);
        ployParameter.testWork(zane);
        ployParameter.testWork(ning);

        "hello".equals("hello");
    }

    public void showEmpAnnual(Employee e){
        System.out.println(e.getAnnual());
    }

    public void testWork(Employee e){
        if(e instanceof Worker){
            Worker w = (Worker)e;
            w.work();
        }
        else if(e instanceof Manager){
            Manager m = (Manager)e;
            m.manage();
        }
    }

}
