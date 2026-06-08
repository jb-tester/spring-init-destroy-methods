package com.mytests.spring.springinitdestroymethods.xmlBeans;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.ImportResource;


@Configuration
@ImportResource({"classpath:spring-config.xml","classpath:spring-config-defaults.xml"})
public class XmlConfiguration {

}
