package assignment1;
/*
Exercise 4.4 Design a data representation for this problem:
. . . Develop a “bank account” program. The program keeps
track of the balances in a person’s bank accounts. Each account
has an id number and a customer’s name. There are three kinds
of accounts: a checking account, a savings account, and a certificate of deposit (CD).
Checking account information also includes the minimum balance. Savings account includes
the interest rate. A CD specifies the interest rate and the maturity
date. Naturally, all three types come with a current balance. . . .
Represent the following examples using your classes:
1. Earl Gray, id# 1729, has $1,250 in a checking account with minimum
balance of $500;
2. Ima Flatt, id# 4104, has $10,123 in a certificate of deposit whose interest rate is 4%
and whose maturity date is June 1, 2005;
3. Annie Proulx, id# 2992, has $800 in a savings account; the account
yields interest at the rate of 3.5%.

                            +--------------------+
           +----------------|    IBankAccount    |----------------------+
           |                +--------------------+                      |
           |                          |                                 |
+-----------------------+   +--------------------------+   +--------------------------------+
|     BChecking         |   |         BSavings         |   |        BCertificateDeposit     |
+-----------------------+   +--------------------------+   +--------------------------------+
|  String customerName  |   |    String customerName   |   |     String customerName        |
|  int idNumber         |   |    int idNumber          |   |     int idNumber               |
|  int minimumBalance   |   |    double interestRate   |   |     double interestRate        |
|  int currentBalance   |   |    int currentBalance    |   |     int currentBalance         |
|                       |   |                          |   |     MaturityDate maturityDate  |
+-----------------------+   +--------------------------+   +--------------------------------+
                                                                           |
                                                                   +----------------+
                                                                   |  MaturityDate  |
                                                                   +----------------+
                                                                   | String month   |
                                                                   | int day        |
                                                                   | int year       |
                                                                   +----------------+
*/

interface IBankAccount {

}

class BChecking {
    String customerName;
    int idNumber;
    int minimumBalance;
    int currentBalance;

    BChecking(String customerName, int idNumber, int minimumBalance, int currentBalance) {
        this.customerName = customerName;
        this.idNumber = idNumber;
        this.minimumBalance = minimumBalance;
        this.currentBalance = currentBalance;
    }
}

class BSavings {
    String customerName;
    int idNumber;
    double interestRate;
    int currentBalance;

    BSavings(String customerName, int idNumber, double interestRate, int currentBalance) {
        this.customerName = customerName;
        this.idNumber = idNumber;
        this.interestRate = interestRate;
        this.currentBalance = currentBalance;
    }
}

class BCertificateDeposit {
    String customerName;
    int idNumber;
    double interestRate;
    int currentBalance;
    MaturityDate maturityDate;

    BCertificateDeposit(String customerName, int idNumber, double interestRate, int currentBalance, MaturityDate maturityDate) {
        this.customerName = customerName;
        this.idNumber = idNumber;
        this.interestRate = interestRate;
        this.currentBalance = currentBalance;
        this.maturityDate = maturityDate;
    }
}

class MaturityDate {
    String month;
    int day;
    int year;

    MaturityDate(String month, int day, int year) {
        this.month = month;
        this.day = day;
        this.year = year;

    }
}



public class ExamplesIBankAccount {
    ExamplesIBankAccount() {}

    MaturityDate june = new MaturityDate("June", 1, 2005);

    BChecking earl = new BChecking("Earl Gray", 1729, 500, 1250);
    BCertificateDeposit ima = new BCertificateDeposit("Ima Flatt", 4104, 4,10123, this.june);
    BSavings annie = new BSavings("Annie Proulx", 2992, 3.5, 800);
}
