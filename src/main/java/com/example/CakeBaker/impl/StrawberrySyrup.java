package com.example.CakeBaker.impl;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
@Qualifier("StrawberrySyrup")
@Component
public class StrawberrySyrup implements Syrup{
    @Override
    public String getSyrup(){
        return "StrawberrySyrup";
    }

}
