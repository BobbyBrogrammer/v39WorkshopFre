package org.example;

import java.time.LocalDate;

public abstract class Person {
    private String name;
    private LocalDate dateOfBirth;
    protected int secret = 25;

    //---------------------Konstruktor-------------------------------
    public Person(String name, LocalDate dateOfBirth) {
        this.name = name;
        this.dateOfBirth = dateOfBirth;
    }
//---------------------Getter&Setter Name----------------------------------------
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
//-----------------Getter&Setter dateOfBirth---------------------------------------
    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }
    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }
//---------------------------------------------------------------------------------

    public String introducePerson() {
        return "Name: " + name + " Date of birth: " + dateOfBirth;
    }

}
