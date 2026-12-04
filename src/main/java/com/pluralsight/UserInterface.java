package com.pluralsight;

import java.util.Scanner;

public class UserInterface {

    public static Scanner scanner = new Scanner(System.in);
    public static boolean run = true;
    public static boolean extra = false;
    public static int pizzaSize = 0;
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
            while (run){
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
        System.out.println("====================================");
        System.out.println("Pleas Select a number");
        System.out.println("1)Add Pizza \n" +
                "2)Add Drink \n" +
                "3)Add Garlic Knots \n"+
                "4)Add Signature Pizza \n" +
                "5)Checkout \n" +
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
                    addSignaturePizza();
                    break;
                case 5:
                    checkout();
                    break;
                case 0:
                    if (order.isEmpty()){
                        System.out.println("order Empty");
                        orderScreen();
                    }
                    scanner.nextLine();
                    boolean asking = true;
                    while (asking) {
                        System.out.println("Do you want to cancel your order? Y/N");
                        String answer = scanner.nextLine();
                        if (answer.equalsIgnoreCase("y")) {
                            System.out.println("Order canceled ");
                            homeScreen();
                            asking = false;
                        } else if (answer.equalsIgnoreCase("n")) {
                            orderScreen();
                            asking = false;
                        } else {
                            System.out.println("Wrong input pleas type Y/N");
                        }
                    }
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
        System.out.println("====================================");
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
                        System.out.println("Thin crust added");
                        run = false;
                        break;
                    case 2:
                        crust = "regular";
                        System.out.println("Regular crust added");
                        run = false;
                        break;
                    case 3:
                        crust = "thick";
                        System.out.println("Thick crust added");
                        run = false;
                        break;
                    case 4:
                        crust = "cauliflower";
                        System.out.println("Cauliflower crust added");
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
        System.out.println("====================================");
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
                        System.out.println("Stuffed crust");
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
        crustSize();
        Pizza pizza = new Pizza(crust,pizzaSize,stuffedCrust);


        // showing a Meat list and save
       // check the user input
        run = true;
            while (run) {
                try {
                    meatDisplay();
                    userInput = scanner.nextInt();
                    switch (userInput) {
                        case 1:
                             extra = askExtra("Meat pepperoni");
                            pizza.addTopping(new Meat("pepperoni", extra));
                            System.out.println("Pepperoni added");
                            break;
                        case 2:
                             extra = askExtra("Meat sausage");
                            pizza.addTopping(new Meat("sausage", extra));
                            System.out.println("Sausage added");
                            break;
                        case 3:
                             extra = askExtra("Meat ham");
                            pizza.addTopping(new Meat("ham", extra));
                            System.out.println("Ham added");
                            break;
                        case 4:
                             extra = askExtra("Meat bacon");
                            pizza.addTopping(new Meat("bacon", extra));
                            System.out.println("Bacon added");
                            break;
                        case 5:
                             extra = askExtra("Meat chicken");
                            pizza.addTopping(new Meat("chicken", extra));
                            System.out.println("Chicken added");
                            break;
                        case 6:
                             extra = askExtra("Meat meatball");
                            pizza.addTopping(new Meat("Meatball", extra));
                            System.out.println("Meatball added");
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
                        extra = askExtra("Cheese mozzarella");
                        pizza.addTopping(new Cheese("Mozzarella", extra));
                        System.out.println("Mozzarella cheese added");
                        break;
                    case 2:
                        extra = askExtra("Cheese Parmesan");
                        pizza.addTopping(new Cheese("Parmesan", extra));
                        System.out.println("Parmesan cheese added");
                        break;
                    case 3:
                        extra = askExtra("Cheese ricotta");
                        pizza.addTopping(new Cheese("Ricotta", extra));
                        System.out.println("Ricotta cheese added");
                        break;
                    case 4:
                        extra = askExtra("Goat cheese");
                        pizza.addTopping(new Cheese("Goat Cheese", extra));
                        System.out.println("Goat cheese added");
                        break;
                    case 5:
                        extra = askExtra("Cheese feta ");
                        pizza.addTopping(new Cheese("Feta", extra));
                        System.out.println("Feta cheese added");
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
                        System.out.println("Onion added");
                        break;
                    case 2:
                        pizza.addTopping(new RegularTopping("Mushrooms"));
                        System.out.println("Mushrooms added");
                        break;
                    case 3:
                        pizza.addTopping(new RegularTopping("Bell peppers"));
                        System.out.println("Bell peppers added");
                        break;
                    case 4:
                        pizza.addTopping(new RegularTopping("Olives"));
                        System.out.println("Olives added");
                        break;
                    case 5:
                        pizza.addTopping(new RegularTopping("Tomatoes"));
                        System.out.println("Tomatoes added");
                        break;
                    case 6:
                        pizza.addTopping(new RegularTopping("Spinach"));
                        System.out.println("Spinach added");
                        break;
                    case 7:
                        pizza.addTopping(new RegularTopping("basil"));
                        System.out.println("Basil added");
                        break;
                    case 8:
                        pizza.addTopping(new RegularTopping("Pineapple"));
                        System.out.println("Pineapple added");
                        break;
                    case 9:
                        pizza.addTopping(new RegularTopping("anchovies"));
                        System.out.println("Anchovies added");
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
                        System.out.println("Marinara added");
                        break;
                    case 2:
                        pizza.addTopping(new Sauces("Alfredo"));
                        System.out.println("Alfredo added");
                        break;
                    case 3:
                        pizza.addTopping(new Sauces("Pesto"));
                        System.out.println("Pesto added");
                        break;
                    case 4:
                        pizza.addTopping(new Sauces("BBQ"));
                        System.out.println("BBQ added");
                        break;
                    case 5:
                        pizza.addTopping(new Sauces("Buffalo"));
                        System.out.println("Buffalo added");
                        break;
                    case 6:
                        pizza.addTopping(new Sauces("Olive oil"));
                        System.out.println("Olive added");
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
        orderScreen();

    }
    // showing a Meat list
    public static void meatDisplay() {
        System.out.println("====================================");
        System.out.println("Select your Toppings");
        if (pizzaSize == 8){
            System.out.println("Meat + $1.00 each");
        } else if (pizzaSize == 12) {
            System.out.println("Meat + $2.00 each");
        } else if (pizzaSize == 16) {
            System.out.println("Meat + $3.00 each");
        }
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
        System.out.println("====================================");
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
        System.out.println("====================================");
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
        System.out.println("====================================");
        System.out.println("Select your cheese");
        if (pizzaSize == 8){
            System.out.println("cheese + $0.75 each");
        } else if (pizzaSize == 12) {
            System.out.println("cheese + $1.50 each");
        } else if (pizzaSize == 16) {
            System.out.println("cheese + $2.25 each");
        }
        System.out.println("1)Mozzarella");
        System.out.println("2)Parmesan");
        System.out.println("3)Ricotta");
        System.out.println("4)Goat Cheese");
        System.out.println("5)Feta");
        System.out.println("0)Done");
    }

    // asking for extra
    public static boolean askExtra (String type){
        System.out.println("====================================");
        if (pizzaSize == 8 && type.startsWith("Meat")){
            System.out.println("Do you want extra " + type +" +$0.50" + "?");
        } else if (pizzaSize == 8 && type.startsWith("Cheese")) {
            System.out.println("Do you want extra " + type +" +$0.30" + "?");
        }else if (pizzaSize == 12 && type.startsWith("Meat")) {
            System.out.println("Do you want extra " + type +" +$1.00" + "?");
        }else if (pizzaSize == 12 && type.startsWith("Cheese")) {
            System.out.println("Do you want extra " + type +" +$0.60" + "?");
        } else if (pizzaSize == 16 && type.startsWith("Meat")) {
            System.out.println("Do you want extra " + type +" +$1.50" + "?");
        }else if (pizzaSize == 16 && type.startsWith("Cheese")) {
            System.out.println("Do you want extra " + type +" +$0.90" + "?");
        }
        System.out.println("1)Yes");
        System.out.println("2)No");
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
        System.out.println("====================================");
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
                        System.out.println("Cola added");
                        run = false;
                        break;
                    case 2:
                        drinkFlavor = "Lemonade";
                        System.out.println("Lemonade added");
                        run = false;
                        break;
                    case 3:
                        drinkFlavor = "Iced tea";
                        System.out.println("Iced added");
                        run = false;
                        break;
                    case 4:
                        drinkFlavor = "Water";
                        System.out.println("Water added");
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
        System.out.println("====================================");
        System.out.println("Select drink size");
        System.out.println("1)Small $2.00");
        System.out.println("2)Medium $2.50");
        System.out.println("3)Large $3.00");
        String drinkSize = "";
        run = true;
        while (run) {
            try {
                userInput = scanner.nextInt();
                switch (userInput) {
                    case 1:
                        drinkSize = "Small";
                        System.out.println("Size small added");
                        run = false;
                        break;
                    case 2:
                        drinkSize = "Medium";
                        System.out.println("Size medium added");
                        run = false;
                        break;
                    case 3:
                        drinkSize= "Large";
                        System.out.println("Size large added");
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
        orderScreen();
    }
    public static void addGarlicKnots(){
        order.addItem(new GarlicKnots());
        System.out.println("garlicKnot added $" + order.getTotal());
        orderScreen();

    }
    public static void checkout(){
        if (order.isEmpty()){
            System.out.println("order Empty");
            orderScreen();
        }
        System.out.println("====================================");
        System.out.println("|| Total:$" + order.getTotal());
        for (OrderItem item : order.getItems()) {
            System.out.println("|| " + item.getDescription() + " is - $" + item.getPrice());
        }
        System.out.println("====================================");
        System.out.println("|| Confirm your order             ||");
        System.out.println("|| 1)Confirm                      ||");
        System.out.println("|| 0)Cancel                       ||");
        System.out.println("====================================");
        boolean confirm= false;
        run = true;
        while (run) {
            try {
                userInput = scanner.nextInt();
                switch (userInput) {
                    case 1:
                        confirm = true;
                        ReceiptWriter.saveReceipt(order);
                        System.out.println("****************************************");
                        System.out.println("+                                      +");
                        System.out.println("+++++ Thank for you ordering here! +++++");
                        System.out.println("+               PIZZA N                +");
                        System.out.println("+                                      +");
                        System.out.println("****************************************");
                        System.out.println();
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
        //
    private static void addSignaturePizza() {
        System.out.println("1)Margherita  ");
        System.out.println("2)Veggie");
        System.out.println("0)Cancel");
        run = true;
        while (run) {
            try {
                userInput = scanner.nextInt();
                switch (userInput) {
                    case 1:
                        crustSize();
                        Pizza pizzaMargherita = new MargheritaPizza(pizzaSize);
                        order.addItem(pizzaMargherita);
                        System.out.println("Total $" + order.getTotal());
                        orderScreen();
                        run = false;
                        break;
                    case 2:
                        crustSize();
                        Pizza pizzaVeggie =new VeggiePizza(pizzaSize);
                        order.addItem(pizzaVeggie);
                        System.out.println("Total $" + order.getTotal());
                        orderScreen();
                        run = false;
                        break;
                    case 0:
                        orderScreen();
                        break;

                    default:
                        System.out.println("Wrong Number Pleas select 1, 2 or 3 Only");
                }

            } catch (Exception e) {
                System.out.println("Wrong input Pleas select 1, 2, or 3 Only");
                scanner.nextLine();
            }

        }
    }


    // Asks for a pizza size and saves it
    public static void crustSize(){
        System.out.println("====================================");
        System.out.println("Select pizza size");
        System.out.println("1)8\" $8.50");
        System.out.println("2)12\" $12.00");
        System.out.println("3)16\" $16.50");
        run = true;
        while (run) {
            try {
                userInput = scanner.nextInt();
                switch (userInput) {
                    case 1:
                        pizzaSize = 8;
                        System.out.println("selected 8\" for $8.50" );
                        run = false;
                        break;
                    case 2:
                        pizzaSize = 12;
                        System.out.println("selected 12\" for $12.00" );
                        run = false;
                        break;
                    case 3:
                        pizzaSize = 16;
                        System.out.println("selected 16\" for $16.50" );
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

    }
}
