package lab1;

/*
        +---------------+
        | Person        |
        +---------------+
        | String name   |
        | int age       |  |
        | String gender |  |
        +---------------+  v
              +-------------+
              | Address     |
              +-------------+
              | String city |
              | String state|
              +-------------+
*/

// to represent a person
class Person {
    String name;
    int age;
    String gender;
    Address address;

// the constructor
Person(String name, int age, String gender, Address address) {
    this.name = name;
    this.age = age;
    this.gender = gender;
    this.address = address;
}
}

// to represent the address of a person
class Address {
    String city;
    String state;

// the constructor
Address(String city, String state) {
    this.city = city;
    this.state = state;
}
}

public class ExamplesPerson {
    Address boston = new Address("Boston", "MA");
    Address warwick = new Address("Warwick", "RI");
    Address nashua = new Address("Nashua", "NH");
    Address cordoba = new Address("Cordoba", "CBA");
    Address rosario = new Address("Rosario", "SF");

    Person tim = new Person("Tim", 23, "Male", this.boston);
    Person kate = new Person("Kate", 22, "Female", this.warwick);
    Person rebecca = new Person("Rebecca", 31, "Non-binary", this.nashua);
    Person carol = new Person("Carol", 28, "Female", this.cordoba);
    Person juan = new Person("Juan", 30, "Male", this.rosario);
}


