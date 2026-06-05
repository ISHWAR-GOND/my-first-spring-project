package org.example.model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component

public class Alien {
    @Value("21")
    private int age;
 @Autowired
@Qualifier("laptop")
    private Computer comp;

//    public Alien() {
//        System.out.println("object created");
//    }
    //    public Alien(int age,Laptop comp){
//        this.age=age;
//        this.comp=comp;
//    }
    public int getAge(){
        return age;
    }




    public void setAge(int age) {
        this.age = age;
    }

    @Autowired
    @Qualifier("laptop")
    public void setCom(Computer comp) {
        this.comp = comp;
    }

    public void code() {
        System.out.println("cod");
        comp.compile();
    }


}
