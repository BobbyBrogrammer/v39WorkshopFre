package org.example;

import java.time.LocalDate;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Employee employee1 = new Employee("Adam", LocalDate.of(2000, 6, 4), 14000);
        Employee employee2 = new Employee("Adam", LocalDate.of(2000, 6, 4), 14000);
        Employee employee3 = new Employee("Adam", LocalDate.of(2000, 6, 4), 14000);
        Employee employee4 = new Employee("Adam", LocalDate.of(2000, 6, 4), 14000);
        Customer customer1 = new Customer("Beril", LocalDate.of(1999, 5, 12));
        Product product1 = new Product("Hammare");

        Person customer2 = new Customer("Kenneth", LocalDate.of(1985, 5, 1));
        Customer customer3 = new Customer("Berit", LocalDate.of(1969, 9, 9));
        System.out.println(employee1.introducePerson());
        System.out.println(employee2.introducePerson());
        employee3.introducePerson();
        employee4.introducePerson();

        System.out.println(customer2.getName()); //Finns i person
        System.out.println(customer3.getName()); //Ärvs från person
        //System.out.println(customer2.getCheckoutCart()); //Fel->Lagrad som en Person, har ej CheckoutCart()
        System.out.println(customer3.getCheckoutCart()); //OK->Finns bara i Customer, inte i Person
        System.out.println(customer2.introducePerson()); //Kör customers version plus "bas" från Person
        System.out.println(customer3.introducePerson());
        //Både Customer och Employee ärver metoden, men dem skriver över den med egen version.
        //även om customer1 är deklarerad som Person så kör Customer sin egna version av introducePerson
        //med hjälp av (super.introducePerson) i Customer och employee så skrivs "bas" versionen som står i Person
        // plus tillägget som finns i Customer och Employee, används för att inte duplicera kod för namn+dateOfBirth

        //Man kan inte anropa subklassens metoder via en variabel deklared som en basklass.
        // Polymorfism gör att Java använder rätt metod(den som överskuggar i subklassen) vid körning

       // System.out.println(Customer.nextCustomerId); //Error ->PRIVATE
       // System.out.println(Employee.nextEmployeeId); //Error ->PRIVATE
        // (secret)protected -> private, sett skillnaden, nekar åtkomst


        System.out.println("Hello Branch!");
        Person person = new Customer(name, 2021);
        int felaktig = "String";
        double = 'Fem';
    }
}