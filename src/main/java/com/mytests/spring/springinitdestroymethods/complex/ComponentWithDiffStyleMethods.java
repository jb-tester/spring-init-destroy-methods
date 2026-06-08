package com.mytests.spring.springinitdestroymethods.complex;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.stereotype.Component;

// inherited and annotated init/destroy methods are not shown
@Component
public class ComponentWithDiffStyleMethods implements InitializingBean, DisposableBean {

    @Override
    public void destroy() throws Exception {
        System.out.println("ComponentWithDiffStyleMethods: Disposable#destroy() method");
    }

    @Override
    public void afterPropertiesSet() throws Exception {
       System.out.println("ComponentWithDiffStyleMethods: InitializingBean#afterPropertiesSet() method");
    }
    @PostConstruct
    public void postConstruct() {
        System.out.println("ComponentWithDiffStyleMethods: PostConstruct#postConstruct() method");
    }
    @PreDestroy
    public void preDestroy() {
        System.out.println("ComponentWithDiffStyleMethods: PreDestroy#preDestroy() method");
    }

    // not invoked:
    public void shutdown() {
        System.out.println("ComponentWithDiffStyleMethods: #shutdown() method");
    }

    // not invoked:
    public void close(){
        System.out.println("ComponentWithDiffStyleMethods: #close() method");
    }
}
