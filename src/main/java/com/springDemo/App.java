package com.springDemo;


import com.springDemo.config.AppConfig;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {

        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

//        Desktop dt = context.getBean(Desktop.class);
//        dt.compile();
//        dt.setRam(16);
//        System.out.println("Ram:- "+dt.getRam());
//        Desktop dt1 = context.getBean(Desktop.class);
//        dt1.compile();
//        System.out.println("Ram1:- "+dt1.getRam());

        Alien al = context.getBean(Alien.class);
        System.out.println(al.getAge());
        al.code();
    }
}
