package lab1;

/*
Problem 3

A deli menu includes soups, salads, and sandwiches. Every item has a name and a price
(in cents - so we have whole numbers only).

For each soup and salad we note whether it is vegetarian or not.

Salads also specify the name of any dressing being used.

For a sandwich we note the kind of bread, and two fillings (e.g peanut butter and jelly;
or ham and cheese). Assume that every sandwich will have two fillings, and ignore extras
(mayo, mustard, tomatoes, lettuce, etc.)

Define classes to represent each of these kinds of menu items. Think carefully about what type
each field of each class should be. Do you need to define any interfaces?
Construct at least two examples each of soups, salads, and sandwiches.
*/

/*
                                         +----------+
                                         |  IMenu   |
                                         +----------+
                                         +----------+
                                              |
                                             / \
                                             ---
                                              |
        ---------------------------------------------------------------------------
                   |                          |                          |
        +----------------------+    +----------------------+    +-----------------+
        |        MSoup         |    |        MSalad        |    |    MSandwich    |
        +----------------------+    +----------------------+    +-----------------+
        | String name          |    | String name          |    | String name     |
        | int price            |    | int price            |    | int price       |
        | boolean isVegetarian |    | boolean isVegetarian |    | String bread    |
        +----------------------+    | String dresssing     |    | String filling1 |
                                    +----------------------+    | String filling2 |
                                                                +-----------------+
*/

// to represent a menu
interface IMenu {
}

// to represent a soup
class MSoup implements IMenu {
    String name;
    int price;
    boolean isVegetarian;

    MSoup(String name, int price, boolean isVegetarian) {
        this.name = name;
        this.price = price;
        this.isVegetarian = isVegetarian;
    }
}

// to represent a salad
class MSalad implements IMenu {
    String name;
    int price;
    boolean isVegetarian;
    String dressing;

    MSalad(String name, int price, boolean isVegetarian, String dressing) {
        this.name = name;
        this.price = price;
        this.isVegetarian = isVegetarian;
        this.dressing = dressing;
    }
}

// to represent a sandwich
class MSandwich implements IMenu {
    String name;
    int price;
    String bread;
    String filling1;
    String filling2;

    MSandwich(String name, int price, String bread, String filling1, String filling2) {
        this.name = name;
        this.price = price;
        this.bread = bread;
        this.filling1 = filling1;
        this.filling2 = filling2;
    }
}

/* A deli menu includes soups, salads, and sandwiches.
Every item has a name and a price (in cents - so we have whole numbers only).
For each soup and salad we note whether it is vegetarian or not.
Salads also specify the name of any dressing being used.
For a sandwich we note the kind of bread, and two fillings (e.g peanut butter and jelly;
or ham and cheese). Assume that every sandwich will have two fillings, and ignore extras
(mayo, mustard, tomatoes, lettuce, etc.) */

public class ExamplesIMenu {
    ExamplesIMenu() {}
    IMenu onion = new MSoup("Onion", 130, true);
    IMenu meat = new MSoup("Meat", 185, false);
    IMenu potatoes = new MSalad("Potatoes", 174, true, "Olive Oil");
    IMenu chicken = new MSalad("Chicken", 235, false, "Ketchup");
    IMenu sweet = new MSandwich("Sweet", 55, "sliced", "peanut butter", "jelly");
    IMenu salty = new MSandwich("Salty", 259, "sourdough", "ham", "cheese");
}