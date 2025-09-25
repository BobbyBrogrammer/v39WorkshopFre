package org.example;

import java.time.LocalDate;
import java.util.ArrayList;

public class Customer extends Person {

    private int customerId;
    private ArrayList<Product> checkoutCart = new ArrayList<Product>();
    private static int nextCustomerId = 0; //statisk, gemensamt för alla Customer

//-------------------Konstruktor-------------------------------------------
    public Customer(String name, LocalDate dateOfBirth) {
        super(name, dateOfBirth);
        nextCustomerId++; //Ökar ID varje gång ett nytt objekt skapas
        this.customerId = nextCustomerId;
        this.secret = 25;
    }
//-----------------Getter&Setter Customer----------------------------
    public int getCustomerId() {
        return customerId;
    }
    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }
//---------------------Getter&Setter ChechkoutCart-------------------------------------------
    public ArrayList<Product> getCheckoutCart() {
        return checkoutCart;
    }
    public void setCheckoutCart(ArrayList<Product> checkoutCart) {
        this.checkoutCart = checkoutCart;
    }
//-------------------------------------------------------------------------
@Override
    public String introducePerson() {
    return super.introducePerson() + " Customer ID: " + customerId;
}
}
