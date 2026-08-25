package org.example.utils;

//import com.github.javafaker.Faker;

import net.datafaker.Faker;

import java.util.Locale;

public class DataFaker {
    //1. Variable
    private DataFaker(){}

    //2. Constructor
    private static Faker faker = new Faker(new Locale("es","CO"));

    //3. Metodo
    public static String fakerNumberOneToNine(){
        return String.valueOf(faker.number().numberBetween(1,9));
    }

}
