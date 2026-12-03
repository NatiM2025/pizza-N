package com.pluralsight;

import java.util.Scanner;

public class UserInterface {

    public static Scanner scanner = new Scanner(System.in);
    public static boolean run = true;
    public static int userInput;
    private static Order order;
    public static void main(String[] args) {
        homeScreen();

    }
    //display home screen and
    public static void homeScreen(){
        System.out.println("===============================");
        System.out.println("=========>> Pizza N <<=========");
        System.out.println("===============================");
        System.out.println();
        run = true;
        while (run == true){
            System.out.println("Pleas select Number");
            System.out.println("1)New order");
            System.out.println("0)Exit");

            // check the user input
            while (true){
                try {
                    userInput = scanner.nextInt();
                    if (userInput == 1){
                        order = new Order();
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
        while (run){
        try {
            userInput = scanner.nextInt();
            switch (userInput) {
                case 1:
                    addPizza();
                    break;
                case 2:
                    addDrink();
                    break;
                case 3:
                    addGarlicKnots();
                    break;
                case 4:
                    checkout();
                    break;
                case 0:
                    homeScreen();
                    break;

                default:
                    System.out.println("Wrong Number Pleas select 1, 2, 3, 4 or 0 Only");
            }

        }catch (Exception e){
            System.out.println("Wrong input Pleas select 1, 2, 3, 4 or 0 Onlyoo");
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
       // check the user input
        run = true;
        boolean extra;
            while (run) {
                try {
                    meatDisplay();
                    userInput = scanner.nextInt();
                    switch (userInput) {
                        case 1:
                             extra = askExtra("Meat");
                            pizza.addTopping(new Meat("pepperoni", extra));
                            break;
                        case 2:
                             extra = askExtra("Meat");
                            pizza.addTopping(new Meat("sausage", extra));
                            break;
                        case 3:
                             extra = askExtra("Meat");
                            pizza.addTopping(new Meat("ham", extra));
                            break;
                        case 4:
                             extra = askExtra("Meat");
                            pizza.addTopping(new Meat("bacon", extra));
                            break;
                        case 5:
                             extra = askExtra("Meat");
                            pizza.addTopping(new Meat("chicken", extra));
                            break;
                        case 6:
                             extra = askExtra("Meat");
                            pizza.addTopping(new Meat("Meatball", extra));
                            break;
                        case 0:
                            run = false;
                            break;
                        default:
                            System.out.println("Wrong Number Pleas select 1, 2, 3, 4, 5, or 6 Only");
                    }

                } catch (Exception e) {
                    System.out.println("Wrong input Pleas select 1, 2, 3, 4, 5, or 6 Only");
                    scanner.nextLine();
                }
            }

// asking user for cheese  and save
// check the user input

        String cheese = "";
        run = true;
        while (run) {
            try {
                cheeseDisplay();
                userInput = scanner.nextInt();
                switch (userInput) {
                    case 1:
                        extra = askExtra("Cheese");
                        pizza.addTopping(new Cheese("Mozzarella", extra));
                        break;
                    case 2:
                        extra = askExtra("Cheese");
                        pizza.addTopping(new Cheese("Parmesan", extra));
                        break;
                    case 3:
                        extra = askExtra("Cheese");
                        pizza.addTopping(new Cheese("Ricotta", extra));
                        break;
                    case 4:
                        extra = askExtra("Cheese");
                        pizza.addTopping(new Cheese("Goat Cheese", extra));
                        break;
                    case 5:
                        extra = askExtra("Cheese");
                        pizza.addTopping(new Cheese("Feta", extra));
                        break;

                    case 0:
                        run = false;
                        break;
                    default:
                        System.out.println("Wrong Number Pleas select 1, 2, 3, 4 or 5 Only");
                }

            } catch (Exception e) {
                System.out.println("Wrong input Pleas select 1, 2, 3, 4 or 5 Only");
                scanner.nextLine();
            }
        }
// asking the user for Regular topping and save
        // check the user input
        String regularTopping = "";
        run = true;
        while (run) {
            try {
                regularToppingDisplay();
                userInput = scanner.nextInt();
                switch (userInput) {
                    case 1:
                        pizza.addTopping(new RegularTopping("Onion"));
                        break;
                    case 2:
                        pizza.addTopping(new RegularTopping("Mushrooms"));
                        break;
                    case 3:
                        pizza.addTopping(new RegularTopping("Bell peppers"));
                        break;
                    case 4:
                        pizza.addTopping(new RegularTopping("Olives"));
                        break;
                    case 5:
                        pizza.addTopping(new RegularTopping("Tomatoes"));
                        break;
                    case 6:
                        pizza.addTopping(new RegularTopping("Spinach"));
                        break;
                    case 7:
                        pizza.addTopping(new RegularTopping("basil"));
                        break;
                    case 8:
                        pizza.addTopping(new RegularTopping("Pineapple"));
                        break;
                    case 9:
                        pizza.addTopping(new RegularTopping("anchovies"));
                        break;
                    case 0:
                        run = false;
                        break;

                    default:
                        System.out.println("Wrong Number Pleas select 1, 2, 3, 4, 5, 6, 7, 8, 9 or 0 Only");
                }

            } catch (Exception e) {
                System.out.println("Wrong input Pleas select 1, 2, 3, 4, 5, 6, 7, 8, 9 or 0 Only");
                scanner.nextLine();
            }
        }


        // asking the user for Sauces and save
        // check the user input
        String sauce= "";
        run = true;
        while (run) {
            try {
                sauceDisplay();
                userInput = scanner.nextInt();
                switch (userInput) {
                    case 1:
                        pizza.addTopping(new Sauces("Marinara"));
                        break;
                    case 2:
                        pizza.addTopping(new Sauces("Alfredo"));
                        break;
                    case 3:
                        pizza.addTopping(new Sauces("Pesto"));
                        break;
                    case 4:
                        pizza.addTopping(new Sauces("BBQ"));
                        break;
                    case 5:
                        pizza.addTopping(new Sauces("Buffalo"));
                        break;
                    case 6:
                        pizza.addTopping(new Sauces("Olive oil"));
                        break;
                    case 0:
                        run = false;
                        break;

                    default:
                        System.out.println("Wrong Number Pleas select 1, 2, 3, 4, 5, 6or 0 Only");
                }

            } catch (Exception e) {
                e.printStackTrace();
                System.out.println("Wrong input Pleas select 1, 2, 3, 4, 5, 6 or 0 Only");
                scanner.nextLine();
            }
        }

        order.addItem(pizza);
        System.out.println(order.getTotal());

    }
    // showing a Meat list
    public static void meatDisplay() {
        System.out.println("Select your Toppings");
        System.out.println("Meat");
        System.out.println("1)pepperoni");
        System.out.println("2)sausage");
        System.out.println("3)ham");
        System.out.println("4)bacon");
        System.out.println("5)chicken");
        System.out.println("6)Meatball");
        System.out.println("0)Done");
    }
    //Showing RegularToppings list
    public static void regularToppingDisplay() {
        System.out.println("Select your RegularTopping");
        System.out.println("1)Onion");
        System.out.println("2)Mushrooms");
        System.out.println("3)Bell peppers");
        System.out.println("4)Olives");
        System.out.println("5)Tomatoes");
        System.out.println("6)Spinach");
        System.out.println("7)basil");
        System.out.println("8)Pineapple");
        System.out.println("9)anchovies");
        System.out.println("0)Done");
    }
    //showing sauce list
    public static void sauceDisplay() {
        System.out.println("Select your Sauce");
        System.out.println("1)Marinara");
        System.out.println("2)Alfredo");
        System.out.println("3)Pesto");
        System.out.println("4)BBQ");
        System.out.println("5)Buffalo");
        System.out.println("6)Olive oil");
        System.out.println("0)Done");
    }
    //Showing cheese list
    public static void cheeseDisplay() {
        System.out.println("Select your cheese");
        System.out.println("1)Mozzarella");
        System.out.println("2)Parmesan");
        System.out.println("3)Ricotta");
        System.out.println("4)Goat Cheese");
        System.out.println("5)Feta");
        System.out.println("0)Done");
    }

    // asking for extra
    public static boolean askExtra (String type){
        System.out.println("Do you want extra " + type + "?");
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
        run = true;
        return extra;
    }
// ask the user for the drink and save
    public static void addDrink(){
        System.out.println("select your drink");
        System.out.println("1)cola");
        System.out.println("2)lemonade");
        System.out.println("3)iced tea");
        System.out.println("4)water");
        System.out.println("0)Done");
        String drinkFlavor = "";
        run = true;
        while (run) {
            try {
                userInput = scanner.nextInt();
                switch (userInput) {
                    case 1:
                        drinkFlavor = "Cola";
                        run = false;
                        break;
                    case 2:
                        drinkFlavor = "Lemonade";
                        run = false;
                        break;
                    case 3:
                        drinkFlavor = "Iced tea";
                        run = false;
                        break;
                    case 4:
                        drinkFlavor = "Water";
                        run = false;
                        break;
                    case 0:
                        run = false;
                        break;
                        default:
                        System.out.println("Wrong Number Pleas select 1, 2, 3, 4 or 0 Only");
                }

            } catch (Exception e) {
                System.out.println("Wrong input Pleas select 1, 2, 3, 4 or 0 Only");
                scanner.nextLine();
            }
        }
        //show the size list and check the user input and save the size

        System.out.println("Select drink size");
        System.out.println("1)Small");
        System.out.println("2)Medium");
        System.out.println("3)Large");
        String drinkSize = "";
        run = true;
        while (run) {
            try {
                userInput = scanner.nextInt();
                switch (userInput) {
                    case 1:
                        drinkSize = "Small";
                        run = false;
                        break;
                    case 2:
                        drinkSize = "Medium";
                        run = false;
                        break;
                    case 3:
                        drinkSize= "Large";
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

        Drink userDrink = new Drink(drinkFlavor,drinkSize);
        order.addItem(userDrink);
        System.out.println(order.getTotal());
    }
    public static void addGarlicKnots(){
        order.addItem(new GarlicKnots());
        System.out.println(order.getTotal());

    }
    public static void checkout(){
        if (order.isEmpty()){
            System.out.println("order Empty");
        }
        System.out.println("Total:$" + order.getTotal());
        for (OrderItem item : order.getItems()) {
            System.out.println(item.getDescription() + " - $" + item.getPrice());
        }

        System.out.println("Confirm your order");
        System.out.println("1)Confirm");
        System.out.println("0)Cancel");
        boolean confirm= false;
        run = true;
        while (run) {
            try {
                userInput = scanner.nextInt();
                switch (userInput) {
                    case 1:
                        confirm = true;
                        run = false;
                        homeScreen();
                        break;
                    case 0:
                        confirm = false;
                        run = false;
                        homeScreen();
                        break;

                    default:
                        System.out.println("Wrong Number Pleas select 1 or 2 Only");
                }

            } catch (Exception e) {
                System.out.println("Wrong input Pleas select 1 or 2 Only");
                scanner.nextLine();
            }

        }

        }
}
