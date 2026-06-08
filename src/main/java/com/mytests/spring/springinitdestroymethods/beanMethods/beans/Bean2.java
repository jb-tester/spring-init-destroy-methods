package com.mytests.spring.springinitdestroymethods.beanMethods.beans;


// destroy method is not detected
public class Bean2 {

    String id;

    // falsely shown as not used though detected as init method:
    private void bean2Init2() {
        System.out.println("bean2 @Bean#initMethod 2...");
    }

    // invoked implicitly by default name
    // falsely shown as not used
    public void shutdown() {
        System.out.println("bean2 is to be destroyed...");
    }


    public String getId() {
        return this.id;
    }

    public Bean2(String id) {
        this.id = id;
    }

    private void bean2Init1() {
        System.out.println("bean2 @Bean#initMethod 1...");
    }

}    