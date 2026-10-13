package com.example.aidemo.config;

import com.example.aidemo.Interceptors.LogInterceptors;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@RequiredArgsConstructor
@Configuration
public class RegisterInterceptor implements WebMvcConfigurer {
    private final LogInterceptors logInterceptors;
    @Override
   public void addInterceptors(InterceptorRegistry registry){
        registry.addInterceptor(logInterceptors);//.excludePathPatterns("/practice/**");
    }

}
