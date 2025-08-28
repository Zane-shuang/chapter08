package com.zane.enum_;

public class Enumeration02 {
    public static void main(String[] args) {
        Season2 autumn = Season2.AUTUMN;
        System.out.println(autumn.name());
        System.out.println(autumn.ordinal());
        Season2[] values = Season2.values();
        for (Season2 value : values) {
            System.out.println(value);
        }

        Season2 autumn1 = Season2.valueOf("AUTUMN");
        System.out.println("autumn1=" +  autumn1);

        System.out.println(Season2.AUTUMN.compareTo(Season2.WINTER));
    }
}

enum Season2{


//    public static final Season SPRING = new Season("春天","爽");
//    public static final Season SUMMER = new Season("夏天","爽");
//    public static final Season AUTUMN = new Season("秋天","爽");
//    public static final Season WINTER = new Season("冬天","爽");

    SPRING("春天","爽"),
    SUMMER("夏天","爽"),
    AUTUMN("秋天","爽"),
    WINTER("冬天","爽"),
    What;

    private String name;
    private String description;

    private Season2(){}

    private Season2(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    @Override
    public String toString() {
        return "Season{" +
                "name='" + name + '\'' +
                ", description='" + description + '\'' +
                '}';
    }
}
