package com.riya.singleton;

import com.riya.access.A;

public class NotSubClass{


    public static void main(String[] args) {
        NotSubClass obj = new NotSubClass();
        A a = new A(45, "Riya Parnami");
        // int n = a.num;   // uncomment: "num has protected access in A"
    }
}
