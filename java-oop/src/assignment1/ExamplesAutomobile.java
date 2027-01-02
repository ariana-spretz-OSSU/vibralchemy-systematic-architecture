package assignment1;

/*
Exercise 2.4 Translate the class diagram in figure 6 into a class definition.
Also create instances of the class.
+-----------------------------------------+
|           Automobile                    |
|-----------------------------------------|
|  String model                           |
|  int price [in dollars]                 |
|  double mileage [in miles per gallon]   |
|  boolean used                           |
+-----------------------------------------+
 */

class Automobile {
    String model;
    int price;
    double mileage;
    boolean used;
    Automobile(String model, int price, double mileage, boolean used) {
        this.model = model;
        this.price = price;
        this.mileage = mileage;
        this.used = used;
    }
}

public class ExamplesAutomobile {
    ExamplesAutomobile() {}
Automobile civic = new Automobile("Honda Civic", 22000, 32.5, false);
Automobile corolla = new Automobile("Toyota Corolla", 14500, 30.0, true);
}