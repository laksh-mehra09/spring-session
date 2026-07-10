package com.laksh;

public class Dev {

    Computer com;


    public void setCom(Computer com) {
        this.com = com;
    }

    public Computer getCom() {
        return com;
    }

    public void build(){
        com.compile();
        System.out.println("Dev are building...");
    }
}
