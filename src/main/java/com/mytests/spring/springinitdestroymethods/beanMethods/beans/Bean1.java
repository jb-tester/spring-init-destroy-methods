package com.mytests.spring.springinitdestroymethods.beanMethods.beans;


public class Bean1 {

    String id;

    public String getId() {
        return this.id;
    }

    public Bean1(String id) {
        this.id = id;
    }
    // falsely shown as not used
    private String bean1Init() {
        System.out.println("bean1 @Bean#initMethod....");
        return "bean1Init";
    }
// falsely shown as not used
    private void bean1Destroy() {
        System.out.println("bean1 @Bean#destroyMethod....");
    }
}