package com.nishadraj.service;

import com.nishadraj.model.Laptop;
import org.springframework.stereotype.Service;

@Service
public class LaptopService {

    public void add(Laptop laptop){
        System.out.println("Method Called");
    }
    public Boolean isGood(Laptop lap)
    {
        return true;
    }
}
