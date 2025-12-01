package com.example.CakeBaker.impl;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
@Qualifier("StrawberryFrosting")
@Component
public class StrawberryFrosting implements Frosting{
    @Override
    public String getFrosting(){
        return "StrawberryFrosting";
    }

}
