package com.example.aidemo.components;

import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.stereotype.Component;

@Component
public class BeanProcessor implements BeanPostProcessor {

//    @Override
    public Object postProcessBeforeInitialization(Object bean, String beanName){
        if(beanName.equals("practiceService"))
        System.out.println("Before initialization: "+ beanName);
        return bean;
    }
    @Override
    public Object postProcessAfterInitialization(Object bean,String beanName){
        if(beanName.equals("practiceService"))
        System.out.println("After intialisation : "+beanName);

        return bean;
    }


}
