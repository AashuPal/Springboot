package com.example.pr;

public class Demop {
    Demop(){
        System.out.println("Winter Started");
    }
    Demop(int i){
        this();
        System.out.println("Yes Started");
    }

    public static void main(String[] args) {
        Demop demo = new Demop(10,10);
    }
}
