package com.example.CakeBaker;

import com.example.CakeBaker.impl.Frosting;
import com.example.CakeBaker.impl.Syrup;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
@Qualifier("bake")
public class CakeBaker {

    final Frosting Frosting;

    final Syrup Syrup;


    public CakeBaker(@Qualifier("StrawberryFrosting") Frosting Frosting,@Qualifier("StrawberrySyrup") Syrup Syrup){
        this.Frosting=Frosting;
        this.Syrup=Syrup;
    }

    public void BakeCake(){
        System.out.println("the cake is baking and the  frosting is "+Frosting.getFrosting()+" and the Syrup is "+Syrup.getSyrup());

    }







}
