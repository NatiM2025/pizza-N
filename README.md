# Pizza N

Pizza N is a console app that helps customers build and order pizzas.

## Description of the Project

Pizza N is an ordering app for a pizza shop.
A customer can build a custom pizza by choosing the crust, size, meats, cheeses, regular toppings, and sauces.
They can also add drinks and garlic knots. At checkout the app shows the order and total, asks the customer to confirm, and then saves a receipt file.

## Class Diagram

<!-- OPTIONAL. Only when the project asks for one (Capstone 2 onward). Export the diagram as a PNG into the
     images folder and keep the line below. If your project has no class diagram, delete this whole section,
     heading included. -->

![Class Diagram](images/class-diagram.png)

## Features

- Starts a new order
- Builds a custom pizza: crust, size, stuffed crust, meats, cheeses, regular toppings, and sauces
- Adds drinks with three sizes and four flavors
- Adds garlic knots
- Shows every item with its price and the total at checkout
- Confirms or cancels the order
- Saves a receipt file named with the date and time
- Rejects invalid menu input and asks again

## User Stories

- As a user, I want to see a menu with options to start an order or exit, so that I can choose what to do next.
- As a user, I want to see a list of products so I can choose items, cancel my order, or check out when I'm done.
- As a customer, I'd like to pick a pizza, choose my toppings, and add extra proteins before checking out.
- As a user, I want to select a drink's size and flavour so that I can customize my drink.
- As a user, I want to see a confirmation after adding an item, so I know it was added successfully.
- As a user, I want to review my order, see the price details and total cost, and confirm my order or cancel before checkout.
- As a user, I want to see a receipt so I can confirm my purchase and keep it for my records.


## Setup

### Prerequisites

- Java 17 (Amazon Corretto), the version used in class.
- IntelliJ IDEA Community Edition: <https://www.jetbrains.com/idea/download/>

### Running the application

1. Clone this repository, or download it as a zip and unzip it.
2. In IntelliJ: File > Open, pick the project folder (the one that holds `pom.xml`), press Open.
3. Wait for IntelliJ to finish indexing (progress bar at the bottom).
4. Open `src/main/java/com/pluralsight/UserInterface.java`. <!-- replace YourMainClassName with the class that has main -->
5. Right-click inside the file and choose Run 'UserInterface.main()'.

### Data and configuration

- The program creates a receipts folder at the project root. Each confirmed order saves a text file there, named with the date and time.

## Technologies Used

- Java 17
- IntelliJ IDEA
- Maven
<!-- Add anything else you used: a library, Maven plugins, an external tool. For a console app this list is short. That is fine. -->

## Demo

<!-- Pictures of the app running: the console for a console app, Insomnia or Swagger for an API.
     Screenshots are enough; a GIF is a bonus.
     1. Create a folder named `images` at the project root, next to `pom.xml`.
     2. Take screenshots of the app in the IntelliJ console (the menu, one feature, one error message):
          Windows: Win + Shift + S, drag a rectangle, then paste into Paint and save as PNG, or open the
                   notification and save. Save into the `images` folder.
          Mac:     Shift + Cmd + 4, drag a rectangle. The file lands on the Desktop; move it into `images`.
     3. Name the files by what they show: `images/menu.png`, `images/search.png`.
     4. Reference each one below with a relative path. No spaces in file names.
     5. Commit the images with the rest of your work (Git > Commit shows them as unversioned files: tick them).
     Optional GIF: LICEcap (free, Windows and Mac, <https://www.cockos.com/licecap/>) records a region of the
     screen straight to a .gif. Keep it under 10 seconds and under 10 MB, save it into `images`. -->

![Main menu](images/menu.png)

![One feature in action](images/feature.png)

## A piece of code I am proud of

getDescription builds a short text for each item, such as the size, crust, stuffed crust, and every topping on a pizza. 
I loop through the toppings and ask each one for its name, so the method works for meats, cheeses, regular toppings, and sauces. 
The receipt writer and the checkout screen both use this text.

```java
@Override
public String getDescription() {
    String text = size + " inch " + crust + " pizza";
    if (stuffedCrust) {
        text += ", stuffed crust";
    }
    for (Topping topping : toppings) {
        if (topping instanceof Meat meat && meat.isExtra()){
            text += ", With extra " + topping.getName();
        }else if (topping instanceof Cheese cheese && cheese.isExtra()){
            text += ", With extra " + topping.getName();
        }
        else {
            text += ", " + topping.getName();
        }
    }
    return text;
}
```

## Future Work
- Build a graphical interface
- Let the customer remove an item from the order before checkout
- Add tax and an optional tip line to the receipt
- Keep a history of past orders and show daily sales totals

## Resources


- Java YearUp Fall 2026 hub: <https://raymaroun.github.io/yearup-java-fall2026/>
- Java workbook
- I used to draw the class diagram: https://app.diagrams.net
## Author

- **Natanim Mekuria**

## Thanks

- Thank you to Raymond Maroun for teaching us, helping us, and helping resolve problems along the way.