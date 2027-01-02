package assignment1;
/*
Exercise 3.1 Design a data representation for this problem:
. . . Develop a “real estate assistant” program. The “assistant” helps real estate agents
locate available houses for clients.
The information about a house includes its kind, the number of
rooms, its address, and the asking price. An address consists of
a street number, a street name, and a city. . . .
Represent the following examples using your classes:
1. Ranch, 7 rooms, $375,000, 23 Maple Street, Brookline;
2. Colonial, 9 rooms, $450,000, 5 Joye Road, Newton; and
3. Cape, 6 rooms, $235,000, 83 Winslow Road, Waltham.

+-----------------------+
|        House          |
+-----------------------+
| String kind           |
| Address address       |--+
| int numberOfRooms     |  |
| int askingPrice       |  |
+-----------------------+  |
                           v
            +---------------------+
            |     Address         |
            +---------------------+
            | int streetNumber    |
            | String streetName   |
            | String city         |
            +---------------------+
 */

class House {
    String kind;
    Address address;
    int numberOfRooms;
    int askingPrice;

    House(String kind, Address address, int numberOfRooms, int askingPrice) {
        this.kind = kind;
        this.address = address;
        this.numberOfRooms = numberOfRooms;
        this.askingPrice = askingPrice;
    }
}

class Address {
    int streetNumber;
    String streetName;
    String city;

    Address(int streetNumber, String streetName, String city) {
        this.streetNumber = streetNumber;
        this.streetName = streetName;
        this.city = city;
    }
}

public class ExamplesHouse {
    ExamplesHouse() {}
    Address brookline = new Address(23, "Maple Street", "Brookline");
    Address newton = new Address(5, "Joye Road", "Newton");
    Address waltham = new Address(83, "Winslow Road", "Waltham");

    House ranch = new House("Ranch", this.brookline, 7, 375000);
    House colonial = new House("Colonial", this.newton, 9, 450000);
    House cape = new House("Cape", this.waltham, 6, 235000);
}

