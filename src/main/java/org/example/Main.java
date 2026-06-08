package org.example;

public class Main {
    static void main() {
        int a = 15;
        int b = 4;
        double c = 3.5;
        double d = 1.5;
        int overflow = Integer.MAX_VALUE + 1;
        String name = "Ainur";
        int age = 18;

        //Арифметические операции над int
        System.out.println(a + b);
        System.out.println(a - b);
        System.out.println(a * b);
        System.out.println(a / b);

        //Арифметические операции над int и double
        System.out.println(c * b + a);
        System.out.println(a / d - b);

        //Логические операции
        System.out.println(a > b);
        System.out.println(b < a);
        System.out.println(b <= a);
        System.out.println(c >= d);
        System.out.println(name.equals("Ainur") && age >= 18);

        //Переполнение
        System.out.println(overflow);
    }
}
