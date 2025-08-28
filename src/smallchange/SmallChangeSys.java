package smallchange;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class SmallChangeSys {
    public static void main(String[] args) {
        boolean flag = true;
        Scanner scanner = new Scanner(System.in);
        String key = "";

        //零钱通明细
        String details = "=============零钱通明细=============";

        //收益入账
        double money = 0;
        double balance = 0;
        Date date = null;
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss"); //用于日期格式化

        //消费
        String note = null;

        do {
            System.out.println("\n=============零钱通菜单=============");
            System.out.println("\t\t\t1 零钱通明细");
            System.out.println("\t\t\t2 收益入账");
            System.out.println("\t\t\t3 消费");
            System.out.println("\t\t\t4 退出");

            System.out.println("请选择(1-4): ");
            key = scanner.next();

            switch (key) {
                case "1":
                    System.out.println(details);
                    break;
                case "2":
                    System.out.print("收益入账金额：");
                    money = scanner.nextDouble();
                    //money 值需要校验
                    if (money < 0.01) {
                        System.out.println("收益金额有误，应不低于0.01元");
                        break;
                    }

                    balance += money;
                    //拼接信息到details
                    date = new Date();
                    details += "\n收益入账:\t+" + money + "\t" + sdf.format(date)
                            + "\t" + "余额:" + balance;
                    break;
                case "3":
                    System.out.print("消费金额：");
                    money = scanner.nextDouble();
                    //money 值需要校验
                    if (money < 0.01) {
                        System.out.println("消费金额有误，应不低于0.01元");
                        break;
                    }

                    if(money > balance) {
                        System.out.println("消费金额有误，不能大于账户余额！");
                        System.out.println("当前余额:" + balance + "元");
                        break;
                    }

                    System.out.print("消费说明：");
                    note =scanner.next();
                    balance -= money;
                    date = new Date();
                    details += "\n" + note + "\t-" + money + "\t" + sdf.format(date)
                            + "\t" + "余额:" + balance;

                    break;
                case "4":
                    String choice = "";
                    while(true){
                        System.out.println("你确定要退出系统吗? y/n");
                        choice = scanner.next();
                        if(choice.equals("y") ||  choice.equals("n")){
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
        } while (flag);

        System.out.println("-------------退出零钱通-------------");
    }
}
