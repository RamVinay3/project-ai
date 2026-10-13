package com.example.aidemo.components;

import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.config.BeanFactoryPostProcessor;
import org.springframework.beans.factory.config.ConfigurableListableBeanFactory;
import org.springframework.stereotype.Component;

@Component
public class BeanFactory implements BeanFactoryPostProcessor {
    @Override
    public void postProcessBeanFactory(ConfigurableListableBeanFactory beanFactory) throws BeansException {
        BeanDefinition definition =
                beanFactory.getBeanDefinition("practiceService");

        System.out.println(
                "Scope = " + definition.getScope()
        );
        System.out.println("Bean Factory is getting called  dude");
    }
}
