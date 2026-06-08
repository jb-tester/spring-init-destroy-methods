package com.mytests.spring.xmlDefaultMethods;

import org.springframework.stereotype.Component;


@Component
public class ComponentWithDefaultXmlInitDestroyMethods {

    // method is detected by debugger, but there are no specicific gutters
    // method is shown as not used
    private void myBeanDestroy(){
        System.out.println("ComponentWithDefaultXmlInitDestroyMethods destroy");
    }

    // method is detected by debugger, but there are no specicific gutters
    // method is shown as not used
    public void myBeanInit(){
        System.out.println("ComponentWithDefaultXmlInitMethods init");
    }
}
