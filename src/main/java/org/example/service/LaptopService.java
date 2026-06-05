package org.example.service;

import org.example.Repo.RepositoryLap;
import org.example.model.Laptop;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LaptopService {
    @Autowired
    private RepositoryLap repo;

    public void addLaptop(Laptop lap){
       repo.save(lap);

    }
    public boolean isGoodForProg(Laptop lap){
        return true;
    }



}
