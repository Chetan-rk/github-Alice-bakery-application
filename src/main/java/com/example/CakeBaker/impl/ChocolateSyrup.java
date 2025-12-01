package com.example.CakeBaker.impl;

import org.springframework.stereotype.Component;

@Component
public class ChocolateSyrup implements Syrup{
    @Override
    public String getSyrup(){
        return "ChocolateSyrup";
    }

}
