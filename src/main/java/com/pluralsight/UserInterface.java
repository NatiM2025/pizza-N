package com.pluralsight;

import java.util.Scanner;

public class UserInterface {

    public static Scanner scanner = new Scanner(System.in);
    public static boolean run = true;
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
        while (run == true){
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
                        run=false;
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
        run = true;
        while (run = true){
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
        run = true;
        while (run) {
            try {
                userInput = scanner.nextInt();
                switch (userInput) {
                    case 1:
                        crust = "thin";
                        run = false;
                        break;
                    case 2:
                        crust = "regular";
                        run = false;
                        break;
                    case 3:
                        crust = "thick";
                        run = false;
                        break;
                    case 4:
                        crust = "cauliflower";
                        run = false;
                        break;
                    case 0:

                        break;

                    default:
                        System.out.println("Wrong Number Pleas select 1, 2, 3, 4 or 0 Only");
                }

            } catch (Exception e) {
                System.out.println("Wrong input Pleas select 1, 2, 3, 4 or 0 Only");
                scanner.nextLine();
            }
        }
// asking the user for stuffed crust and save true or false
        System.out.println("Do you want stuffed crust?");
        System.out.println("1)Yes");
        System.out.println("2)No");
        boolean stuffedCrust = false;
        run = true;
        while (run) {
            try {
                userInput = scanner.nextInt();
                switch (userInput) {
                    case 1:
                        stuffedCrust = true;
                        run = false;
                        break;
                    case 2:
                        stuffedCrust = false;
                        run = false;
                        break;

                    default:
                        System.out.println("Wrong Number Pleas select 1 or 2 Only");
                }

            } catch (Exception e) {
                System.out.println("Wrong input Pleas select 1 or 2 Only");
                scanner.nextLine();
            }

        }

        //show the size list and check the user input and save the size

        System.out.println("Select pizza size");
        System.out.println("1)8\"");
        System.out.println("2)12\"");
        System.out.println("3)16\"");
        int size = 0;
        run = true;
        while (run) {
            try {
                userInput = scanner.nextInt();
                switch (userInput) {
                    case 1:
                        size = 8;
                        run = false;
                        break;
                    case 2:
                        size = 12;
                        run = false;
                        break;
                    case 3:
                        size = 16;
                        run = false;
                        break;

                    default:
                        System.out.println("Wrong Number Pleas select 1, 2 or 3 Only");
                }

            } catch (Exception e) {
                System.out.println("Wrong input Pleas select 1, 2, or 3 Only");
                scanner.nextLine();
            }

        }
        Pizza pizza = new Pizza(crust,size,stuffedCrust);


// showing a Meat list and save
           System.out.println("Select your Toppings");
            System.out.println("Meat");
            System.out.println("1)pepperoni");
            System.out.println("2)sausage");
            System.out.println("3)ham");
            System.out.println("4)bacon");
            System.out.println("5)chicken");
            System.out.println("6)Meatball");

// check the user input
        run = true;
        boolean extra;
            while (run) {
                try {
                    userInput = scanner.nextInt();
                    switch (userInput) {
                        case 1:
                             extra = askExtra();
                            pizza.addTopping(new Meat("pepperoni", extra));
                            return;
                        case 2:
                             extra = askExtra();
                            pizza.addTopping(new Meat("sausage", extra));
                            return;
                        case 3:
                             extra = askExtra();
                            pizza.addTopping(new Meat("hame", extra));
                            return;
                        case 4:
                             extra = askExtra();
                            pizza.addTopping(new Meat("bacon", extra));
                            return;
                        case 5:
                             extra = askExtra();
                            pizza.addTopping(new Meat("chicken", extra));
                            return;
                        case 6:
                             extra = askExtra();
                            pizza.addTopping(new Meat("Meatball", extra));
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


            // asking for extra Meat

    }
    public static boolean askExtra (){
        System.out.println("Do you want extra meat?");
        System.out.println("1)Yes");
        System.out.println("2)No");
        boolean extra = false;
        run = true;
        while (run) {
            try {
                userInput = scanner.nextInt();
                switch (userInput) {
                    case 1:
                        extra = true;
                        run = false;
                        break;
                    case 2:
                        extra = false;
                        run = false;
                        break;

                    default:
                        System.out.println("Wrong Number Pleas select 1 or 2 Only");
                }

            } catch (Exception e) {
                System.out.println("Wrong input Pleas select 1 or 2 Only");
                scanner.nextLine();
            }

        }
        return extra;
    }

    public static void addDrink(){
        System.out.println("drink");
    }
    public static void addGarlicKnots(){

    }
    public static void checkout(){

    }
}
