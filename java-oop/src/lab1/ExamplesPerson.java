package lab1;

/* Problem 1

Here is a data definition in DrRacket:

;; to represent a person
;; A Person is (make-person String Number String)
(define-struct person [name age gender])

(define tim (make-person "Tim" 23 "Male"))
(define kate (make-person "Kate" 22 "Female"))
(define rebecca (make-person "Rebecca" 31 "Non-binary"))
Draw the class diagram that represents this data.

Define the class Person that implements this data definition and the class ExamplesPerson
that contains the examples defined above.
*/

/*
Problem 2

Modify your data definitions so that for each person we also record the person’s address.
For each person’s address we only record the city and the state; each of these should be its own field. Create an Address class to contain the address information, then modify the Person data definition to include an Address.

Draw the class diagram for this data definition

Define Java classes that represent this data definition.

Tim lives in Boston, MA, Kate lives in Warwick, RI, and Rebecca lives in Nashua, NH.

Make examples of these data and add two more people.
*/

/*
        +---------------+
        | Person        |
        +---------------+
        | String name   |
        | int age       |  |
        | String gender |  |
        +---------------+  v
              +-------------+
              |   Address   |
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


