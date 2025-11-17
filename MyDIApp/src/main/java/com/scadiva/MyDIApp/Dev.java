package com.scadiva.MyDIApp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Dev {

    // Laptop laptop; //by def null
    @Autowired //field injection
    @Qualifier("laptop")
    private Computer comp;
    //private Laptop laptop;

//    public Dev(Laptop laptop) {  //constructor injection
//        this.laptop = laptop;
//    }

//    @Autowired
//    public void setLaptop(Laptop laptop) { //setter injection
//        this.laptop = laptop;
//    }
//constructor and setter injection are better than field injection comparatively

    public void build() {

        //laptop.compile();
        //debug();
        comp.compile();
        System.out.println("Working on Awesome Project");
    }

}
