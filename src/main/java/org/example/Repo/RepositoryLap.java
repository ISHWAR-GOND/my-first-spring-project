package org.example.Repo;

import org.example.model.Laptop;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

@Component
@Repository
public class RepositoryLap {
    public void save(Laptop lap){
        System.out.println("Saved in database");


    }
}
