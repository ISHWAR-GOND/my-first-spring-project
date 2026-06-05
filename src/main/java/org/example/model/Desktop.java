package org.example.model;

import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
@Scope("prototype")
@Component
public class Desktop implements Computer {
    public Desktop(){
        System.out.println("desktop object created");
    }

    public void compile(){
        System.out.println("compiling by desk");
    }

}
