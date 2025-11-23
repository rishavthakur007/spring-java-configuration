package com.springDemo.config;

import com.springDemo.Alien;
import com.springDemo.Computer;
import com.springDemo.Desktop;
import org.springframework.beans.factory.annotation.Configurable;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Scope;

@Configurable

public class AppConfig {
    @Bean(name = {"Beast","Fav"})
    @Scope("prototype")
    public Desktop desktop(){
        return new Desktop();
    }
    @Bean
    public Alien alien(Computer com){
        Alien al = new Alien();
        al.setAge(23);
        al.setCom(com);
        return al;
    }
}
