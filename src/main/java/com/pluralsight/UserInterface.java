package com.pluralsight;

import java.util.Scanner;

public class UserInterface {

    public static Scanner scanner = new Scanner(System.in);
   public static boolean run = false;

    public static void main(String[] args) {
        homeScreen();

    }

    public static void homeScreen(){
        System.out.println("===============================");
        System.out.println("=========>> Pizza N <<=========");
        System.out.println("===============================");
        System.out.println();
        while (run == false){
            System.out.println("Pleas select Number");
            System.out.println("1)New order");
            System.out.println("0)Exit");
            int userInput;
            while (true){
                try {
                    userInput = scanner.nextInt();
                    if (userInput == 1){
                        orderScreen();
                        return;
                    } else if (userInput == 0) {
                        run=true;
                        System.out.println("========= See you nex time! =========");
                    }else {
                        System.out.println("Wrong Number Pleas select 1 or 0 ");
                    }
                    break;
                }catch (Exception e){
                    System.out.println("Wrong input Pleas select 1 or 0 Only");
                    scanner.nextLine();
                }
            }



        }

    }
    public static void orderScreen(){

    }
    public static void addPizza(){

    }
    public static void addDrink(){

    }
    public static void addGarlicKnots(){

    }
    public static void checkout(){

    }
}
