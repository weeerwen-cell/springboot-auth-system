package org.apache.maven.archetypes;

import org.junit.jupiter.api.Test;

public class ThreadLocalTest {

    @Test
    public void testThreadLocalSetAndGet(){

        //提供一个threadLocal对象
        ThreadLocal t1 = new ThreadLocal();

        new Thread(()->{
            t1.set("wukong");
            System.out.println(Thread.currentThread().getName()+ ":"+ t1.get());
            System.out.println(Thread.currentThread().getName()+ ":"+ t1.get());
            System.out.println(Thread.currentThread().getName()+ ":"+ t1.get());


        },"blue").start();


        new Thread(()->{
            t1.set("beijing_duck");
            System.out.println(Thread.currentThread().getName() + ":" + t1.get());
            System.out.println(Thread.currentThread().getName() + ":" + t1.get());
            System.out.println(Thread.currentThread().getName() + ":" + t1.get());
        },"red").start();

    }


}
