package org.example.homework;

import java.util.Scanner;

public class StaticEx {


    //1

//    static int amountOfSubjects;
//    static String dayOfWeek;


//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.println("choose a day of week: 1-Monday, 2-Tuesday, 3-Wednesday, 4-Thursday, 5-Friday, 6/7 - are weekend");
//        int choice = sc.nextInt();
//        switch (choice) {
//            case 1:
//                Monday();
//                break;
//            case 2:
//                Tuesday();
//                break;
//            case 3:
//                Wednesday();
//                break;
//            case 4:
//                Thursday();
//                break;
//            case 5:
//                Friday();
//                break;
//            case 6:
//                Weekend();
//                break;
//            case 7:
//                Weekend();
//                break;
//            default:
//                System.out.println("there is no such day");
//        }
//    }
//
//
//    static void Monday() {
//        amountOfSubjects = 3;
//        dayOfWeek = "Monday";
//        System.out.println("Today is " + dayOfWeek);
//        System.out.println("you have " + amountOfSubjects + " subjects");
//    }
//
//    static void Tuesday() {
//        amountOfSubjects = 5;
//        dayOfWeek = "Tuesday";
//        System.out.println("Today is " + dayOfWeek);
//        System.out.println("you have " + amountOfSubjects + " subjects");
//    }
//
//    static void Wednesday() {
//        amountOfSubjects = 2;
//        dayOfWeek = "Wednesday";
//        System.out.println("Today is " + dayOfWeek);
//        System.out.println("you have " + amountOfSubjects + " subjects");
//    }
//
//    static void Thursday() {
//        amountOfSubjects = 4;
//        dayOfWeek = "Thursday";
//        System.out.println("Today is " + dayOfWeek);
//        System.out.println("you have " + amountOfSubjects + " subjects");
//    }
//
//    static void Friday() {
//        amountOfSubjects = 3;
//        dayOfWeek = "Friday";
//        System.out.println("Today is " + dayOfWeek);
//        System.out.println("you have " + amountOfSubjects + " subjects");
//    }
//
//    static void Weekend() {
//        amountOfSubjects = 0;
//        dayOfWeek = "Relax";


        //2


    static String result;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        checkNumber(number);

        System.out.println("The number is " + result);
    }

    static void checkNumber(int number) {
        if (number % 2 == 0) {
            result = "even";
        } else {
            result = "odd";
        }
    }
}





