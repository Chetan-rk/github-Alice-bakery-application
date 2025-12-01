package com.example.CakeBaker.impl;

import org.springframework.stereotype.Component;

@Component
public class ChocolateFrosting implements Frosting{
    @Override
    public String getFrosting(){
        return "ChocolateFrosting";
    }

}
