package com.zane.enum_;

public class Enumeration01 {
    public static void main(String[] args) {
        System.out.println(Season.SPRING.toString());
    }
}

class Season{
    private String name;
    private String description;

    public static final Season SPRING = new Season("春天","爽");
    public static final Season SUMMER = new Season("夏天","爽");
    public static final Season AUTUMN = new Season("秋天","爽");
    public static final Season WINTER = new Season("冬天","爽");

    private Season(String name, String description) {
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
