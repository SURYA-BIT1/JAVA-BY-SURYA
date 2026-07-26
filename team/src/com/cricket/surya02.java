package com.cricket;

public class   surya02 {
    static void greet(String name) {
        System.out.println("Hello " + name);
    }
    void greet(int age) {
    	System.out.println("age:"+ age);
    }

    public static void main(String[] args) {
    	surya02 s=new surya02();
    	s.age=22;
        greet("Surya");
    }
}
