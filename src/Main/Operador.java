package Main;

import java.sql.SQLOutput;

public class Operador {
    public static void main(String[] args) {
        int num1 = 2;
        int num2 = 5;


        String Num1 = "" + num1;
        String Num2 = "" + num2; //Concatetamos los numeros con String le damos valor a "Num1" y "Num2" encerrados con ("" + num2)


        System.out.println(num1 + " + " + num2 + " = " + (num1 + num2));
        System.out.println(Num1 + " + " + Num2 + " = " + (Num1 + Num2));
        System.out.println(num1 + " ^ " + num2 + " = " + (num1^num2));
        System.out.println(num1 + " % " + num2 + " = " + (num1%num2));
        System.out.println(num1 + " < " + num2 + " = " + (num1<num2));
        System.out.println(num1 + " > " + num2 + " = " + (num1>num2));
        System.out.println(num1 + " <= " + num2 + " = " + (num1<=num2));
        System.out.println(num1 + " >= " + num2 + " = " + (num1>=num2));
        System.out.println(num1 + " == " + num2 + " = " + (num1==num2));
        System.out.println(num1 + " ! " + num2 + " = " + (num1!=num2));





    }
}
