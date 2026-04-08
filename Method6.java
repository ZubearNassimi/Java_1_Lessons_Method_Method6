package Lessons.Method;

import javax.swing.*;
public class Method6
{
    public static void main(String[]args)
    {
        double n1 = Double.parseDouble(JOptionPane.showInputDialog("Enter first number"));
        double n2 = Double.parseDouble(JOptionPane.showInputDialog("Enter second number"));

        System.out.println("Maximum of "+n1+" and "+n2+" is " +max(n1, n2));
    }

    public static double max(double a,double b)
    {
        if (a>b)
            return a;
        else
            return b;
    }
}

//max method can be before or after main method.

//methods and functions can be written in 4 different style.(in any programming language not only Java)
//1. Lessons.Method.Method with no input and with no return type
//2. Lessons.Method.Method with no input and with return type
//3. Lessons.Method.Method with input and no return type
//4. Lessons.Method.Method with input and with return type

// so far we have leaned #4.
