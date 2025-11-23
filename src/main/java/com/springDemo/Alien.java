package com.springDemo;


public class Alien {

    int age;
    Computer com;
    public Alien() {
        System.out.println("Alian object is created!!!");
    }

    public Computer getCom() {
        return com;
    }

    public void setCom(Computer com) {
        this.com = com;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void code(){
        System.out.println("Coading");
        com.compile();
    }
}
