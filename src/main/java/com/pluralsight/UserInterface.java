package com.pluralsight;

import java.util.Scanner;

public class UserInterface {

    public static Scanner scanner = new Scanner(System.in);
    public static boolean run = false;
    public static int userInput;
    public static void main(String[] args) {
        homeScreen();

    }
    //display home screen and
    public static void homeScreen(){
        System.out.println("===============================");
        System.out.println("=========>> Pizza N <<=========");
        System.out.println("===============================");
        System.out.println();
        while (run == false){
            System.out.println("Pleas select Number");
            System.out.println("1)New order");
            System.out.println("0)Exit");

            // check the user input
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
                scanner.nextLine();
            }



        }

    }
    //display product list
    public static void orderScreen(){
        System.out.println();
        System.out.println("Pleas Select a number");
        System.out.println("1)Add Pizza \n" +
                "2)Add Drink \n" +
                "3)Add Garlic Knots \n" +
                "4)Checkout \n" +
                "0)Cancel Order");

        // check the user input
        while (true){
        try {
            userInput = scanner.nextInt();
            switch (userInput) {
                case 1:
                    addPizza();
                    return;
                case 2:
                    addDrink();
                    return;
                case 3:
                    addGarlicKnots();
                    return;
                case 4:
                    checkout();
                    return;
                case 0:
                    homeScreen();
                    return;

                default:
                    System.out.println("Wrong Number Pleas select 1, 2, 3, 4 or 0 Only");
            }

        }catch (Exception e){
            System.out.println("Wrong input Pleas select 1, 2, 3, 4 or 0 Only");
            scanner.nextLine();
        }
        }
    }
    public static void addPizza(){
        // showing a Crust list and save
        System.out.println("Select your crust");
        System.out.println("1)Thin");
        System.out.println("2)Regular");
        System.out.println("3)Thick");
        System.out.println("4)Cauliflower");
        System.out.println("0)Done");
        String crust = "";
// check the user input
        while (true) {
            try {
                userInput = scanner.nextInt();
                switch (userInput) {
                    case 1:
                        crust = "thin";
                        return;
                    case 2:
                        crust = "regular";
                        return;
                    case 3:
                        crust = "thick";
                        return;
                    case 4:
                        crust = "cauliflower";
                        return;
                    case 0:

                        return;

                    default:
                        System.out.println("Wrong Number Pleas select 1, 2, 3, 4 or 0 Only");
                }

            } catch (Exception e) {
                System.out.println("Wrong input Pleas select 1, 2, 3, 4 or 0 Only");
                scanner.nextLine();
            }
// showing a Meat list and save
            System.out.println("Select your Toppings");
            System.out.println("Meat");
            System.out.println("1)pepperoni");
            System.out.println("2)sausage");
            System.out.println("3)ham");
            System.out.println("4)bacon");
            System.out.println("5)chicken");
            System.out.println("5)Meatball");
            System.out.println("0)Done");
// check the user input
            while (true) {
                try {
                    userInput = scanner.nextInt();
                    switch (userInput) {
                        case 1:

                            return;
                        case 2:

                            return;
                        case 3:

                            return;
                        case 4:

                            return;
                        case 5:

                            return;
                        case 6:

                            return;
                        case 0:

                            return;

                        default:
                            System.out.println("Wrong Number Pleas select 1, 2, 3, 4, 5, 6 or 0 Only");
                    }

                } catch (Exception e) {
                    System.out.println("Wrong input Pleas select 1, 2, 3, 4, 5, 6 or 0 Only");
                    scanner.nextLine();
                }
            }
        }

        // asking for extra Meat

    }

    public static void addDrink(){
        System.out.println("drink");
    }
    public static void addGarlicKnots(){

    }
    public static void checkout(){

    }
}
