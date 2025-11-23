package com.springDemo;

public class Desktop implements Computer {
    int ram =0;
    public Desktop() {
        System.out.println("Desktop Initiated");
    }

    public int getRam() {
        return ram;
    }

    public void setRam(int ram) {
        this.ram = ram;
    }

    @Override
    public void compile() {
        System.out.println("Compiling in desktop!!!");
    }
}
