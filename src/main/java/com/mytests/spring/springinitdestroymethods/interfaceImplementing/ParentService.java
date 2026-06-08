package com.mytests.spring.springinitdestroymethods.interfaceImplementing;

import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;


public interface ParentService extends InitializingBean, DisposableBean {
    String getId();
}
