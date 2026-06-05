package org.example.model;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Laptop implements Computer {
  public Laptop() {
        System.out.println("laptop created");
  }
    @Override
    public void compile(){
        System.out.println("compiling by lap");
        }
}

