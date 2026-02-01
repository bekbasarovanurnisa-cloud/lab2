package org.example;


public class Main {

    int  age;
    String name ;
    int a ;
    int b;
    int sum;
     public static void main(String[] args) {

         Main obj = new Main();
         obj.printage();
         obj.printName();
         obj.sum();
    }

    void printage(){    //если бы было статик то вызываем просто название в мейне printage()
        age = 21;
        name = "sam";
        System.out.println(age);
        System.out.println(name);

        }
        void printName(){
         age = 22;
         name="ll";

            System.out.println(name);
            System.out.println(age);
        }

        void sum(){
         a= 21;
         b = 33;
         sum  = a+b;
            System.out.println(sum);
        }

    }

