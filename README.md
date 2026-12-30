# Capstone 3 API

<!-- HOW TO USE THIS TEMPLATE
     Save it as README.md at the root of your project, next to pom.xml. Replace every comment like this one
     with your own text; comments do not show on GitHub, so what you leave untouched shows as an empty heading.
     Two sections are optional and say so: Class Diagram, and Data and configuration. When your project does not
     need one, delete the whole section, heading included. Every other section stays. -->
Video game store API that connects a customer to a database through controllers and services.
<!-- One sentence under the title: what the app is, for whom.
     Example: A console app that keeps a store's inventory in a csv file and lets a clerk search it. -->

## Description of the Project
The API lets users interact with a front-end application for easy online shopping. 
The API uses controllers, services, and repositories to connect the user between the
front-end and a database. The user can browse the store, add items to their cart, and
place an order.
<!-- Three to five sentences. What the application does, who uses it, what problem it solves.
     Write it for someone who has never seen the workbook: a recruiter, a classmate, you in six months. -->


## Features

<!-- One bullet per thing the app can do, in the order of your menu. Mark bonuses.
     For an API (Capstone 3), one line per endpoint instead: method, path, what it does.
     Be honest: list what works. If something is half done, say so under Future Work instead.
     Example:
     - Shows every product in the store
     - Searches products by name (bonus) -->

- GET/categories Returns all of the categories
- GET/categories/{id} Returns the category with the specified ID
- GET/{categoryId}/products Returns all of the products within the specified category
- POST/categories Adds a new category to the database
- PUT/categories/{id} Updates the values of the category with the specified ID
- GET/products Returns all of the products
- GET/products/{id} Returns the product with the specified ID
- POST/products Adds a new product to the database
- PUT/products/{id} Updates the values of the product with the specified ID
- DELETE/products/{id} Removes the specified product from the database
- GET/cart Returns the shopping cart of the current user
- POST/cart/products/{productId} Adds the specified product to the users cart
- PUT/cart/products/{productId} Updates the quantity of a product in the users cart
- DELETE/cart Empties the current users cart
- GET/profile Returns the current users profile
- PUT/profile Updates the values in the current users profile
- POST/orders Adds a new order to the database based on the items in the current users cart

## User Stories

<!-- The stories you worked from, one per bullet, in the format you learned in Workbook 3b:
     As a [type of user], I want [some goal] so that [some reason].
     Same text as the cards on your GitHub project board. -->

- As a user I want to be able to sort by categories so I can easily find the kind of products i'm looking for
- As a user I want the website to function properly so I can use it without issues
- As a user I want to be able to filter what games I search for so it is easy to find what I'm looking for
- As an admin I want to be able to change the values of products so that I can keep the store up to date
- As a user I want items in my cart to save when I log out so I dont have to add them again when I come back
- As a user I want to be able to view and update my profile to keep it up to date
- As a user I want to be able to place an order so I can purchase the items in my cart


## Setup

### Prerequisites

- Java 17 (Amazon Corretto), the version used in class.
- IntelliJ IDEA Community Edition: <https://www.jetbrains.com/idea/download/>

### Running the application

1. Clone this repository, or download it as a zip and unzip it.
2. In IntelliJ: File > Open, pick the project folder (the one that holds `pom.xml`), press Open.
3. Wait for IntelliJ to finish indexing (progress bar at the bottom).
4. Open `src/main/java/org/yearup/ECommerceApplication.java`. <!-- replace YourMainClassName with the class that has main -->
5. Right-click inside the file and choose Run 'ECommerceApllication.main()'.

### Data and configuration

<!-- OPTIONAL. Anything the program needs that is not code: data files and where they must sit, files the
     program creates, a database script to run first, a settings file to edit (connection, port).
     If there is nothing, delete this subsection, heading included.
     Example:
     - `inventory.csv` sits at the project root, next to `pom.xml`. The program reads it at start.
     - `logs.txt` is created by the program at the project root on the first run. -->

- `create_database_videogamestore.sql` sits in `database` folder in project root. The application performs actions on the databse

## Technologies Used

- Java 17
- IntelliJ IDEA
- MySQL
- Insomnia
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

![One feature in action](images/cart.gif)

## A piece of code I am proud of

<!-- Paste one short block of your own code (5 to 15 lines) between the three backticks, then write two
     or three sentences: what it does and why you chose to write it that way. This is what you show on
     demo day and what you talk about in an interview. -->

```java
public ShoppingCart getByUserId(int userId)
    {
        // load the user's cart rows, look up each product, and build the ShoppingCart
        List<CartItem> cartItems = shoppingCartRepository.findByUserId(userId);
        Map<Integer, ShoppingCartItem> items = new HashMap<>();

        // Creates ShoppingCartItems from the found CartItems
        cartItems.forEach(cartItem -> {
                    ShoppingCartItem item = new ShoppingCartItem();

                    item.setProduct(productService.getById(cartItem.getProductId()));
                    item.setQuantity(cartItem.getQuantity());

                    items.put(cartItem.getProductId(), item);
                });

        // Creates a shopping cart and adds the ShoppingCartItems
        ShoppingCart cart = new ShoppingCart();
        cart.setItems(items);

        return cart;
    }
```
Creates a shopping cart from cart items stored in the database with the current users ID.
I wrote it this way so that if a user logged out with items still in their cart the
items would still be their when they logged back in.

## Future Work

<!-- What you would add or fix next, one bullet each. Unfinished bonuses belong here. -->

- Make small improvements and clean up some of the code
- Customize the design of the front-end

## Resources

<!-- What helped you: the workbook, the week's hub pages, a tutorial, a documentation page. Real links. -->

- Java YearUp Fall 2026 hub: <https://raymaroun.github.io/yearup-java-fall2026/>
- Stack Overflow: <https://stackoverflow.com/questions>
- CodeJava: <https://www.codejava.net/>

## Author

<!-- Your name and, if you like, your GitHub profile link. For a team workshop, one line per person with what each one built. -->

- **Daniel Daube**

## Thanks

<!-- Optional. The people who helped: the instructor, a classmate who debugged with you, a mentor. -->

- Thank you to Raymond for being a great instructor