package smallchange;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class SmallChange {
    public static void main(String[] args) {
        boolean flag = true;
        Scanner scanner = new Scanner(System.in);
        String details = "---零钱通明细---";

        double balance = 0;
        double money = 0;

        Date date = null;
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

        do{
            System.out.println("---零钱通菜单---");
            System.out.println("1零钱通明细");
            System.out.println("2收益入账");
            System.out.println("3消费");
            System.out.println("4退出");
            System.out.println("请选择(1-4)");

            int key = scanner.nextInt();

            switch (key){
                case 1:
                    System.out.println(details);
                    break;
                case 2:
                    System.out.print("收益金额：");
                    money = scanner.nextDouble();
                    if(money<0){
                        System.out.println("收益金额有误！");
                        break;
                    }
                    balance += money;
                    date = new Date();
                    details += "\n收益入账\t+" + money + "\t"
                            + sdf.format(date) + "\t余额:" + balance;
                    break;
                case 3:
                    System.out.print("消费金额：");
                    money = scanner.nextDouble();
                    if(money<0){
                        System.out.println("消费金额有误！");
                        break;
                    }
                    if(money>balance){
                        System.out.println("消费金额不能超过余额！当前余额:" +  balance);
                        break;
                    }
                    balance -= money;
                    date = new Date();
                    details += "\n收益入账\t-" + money + "\t"
                            + sdf.format(date) + "\t余额:" + balance;
                    break;
                case 4:
                    String choice = "";
                    while(true){
                        System.out.println("你确定退出系统吗?(y/n)");
                        choice = scanner.next();
                        if(choice.equals("y") || choice.equals("n")){
                            break;
                        }
                    }
                    if(choice.equals("y")){
                        flag = false;
                    }
                    break;
                default:
                    System.out.println("选择有误！请重新选择");
            }
        }while(flag);

        System.out.println("---退出零钱通系统---");
    }
}
