package task39;

import java.lang.reflect.*;

class Student{

    public void show(){

        System.out.println(
                "Reflection Example");

    }

}

class ReflectionDemo {

    public static void main(String[] args)
            throws Exception{

        Class cls=
                Class.forName("Student");

        Method methods[]=
                cls.getDeclaredMethods();

        for(Method m:methods){

            System.out.println(
                    m.getName());

        }

        Object obj=
                cls.getDeclaredConstructor()
                        .newInstance();

        Method method=
                cls.getMethod("show");

        method.invoke(obj);

    }

}