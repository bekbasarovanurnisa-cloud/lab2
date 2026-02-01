package org.example;

public class ClassWork {
    String name="Nisa";
    int age = 18;

   public static void main(String[] args) {
      ClassWork obj = new ClassWork();
      obj.printage(12);
      obj.printname("isa");
   }
   void printname(String name){

       System.out.println(name); //вызывает локальный потому что название локального и глобального одинковые
       System.out.println(this.name);


    }
    void printage(int age) {
        System.out.println(age);
        System.out.println(this.age);
    }
}
