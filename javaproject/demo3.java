package javaproject;

import java.util.Scanner;

public class demo3 {
    public static void main(String[] args) {
        // ENHANCED SWITCH
        Scanner scanner = new Scanner(System.in);
        String day;
        System.out.print("ENTER A DAY:");
        day = scanner.nextLine();
        switch (day) {
            case "Monday" -> System.out.println("ITS A WEEKDAY!");
            case "Tuesday", "Wednesday", "Thursday", "Friday" -> System.out.println("ITS A WEEKDAY");
            case "Saturday", "Sunday" -> System.out.println("ITS WEEKEND");
            default -> System.out.println(day + " Its not a day");
        }
        scanner.close();

    }

}
