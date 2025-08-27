package com.nishadraj.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Alien {

    int rollNo;
    String sName;

    public int getRollNo() {
        return rollNo;
    }

    public String getsName() {
        return sName;
    }

    public void setRollNo(int rollNo) {
        this.rollNo = rollNo;
    }

    public void setsName(String sName) {
        this.sName = sName;
    }

    @Override
    public String toString() {
        return "Alien{" +
                "rollNo=" + rollNo +
                ", sName='" + sName + '\'' +
                '}';
    }

    @Autowired
    Laptop laptop;

    public void code()
    {
        laptop.compile();
    }
}
