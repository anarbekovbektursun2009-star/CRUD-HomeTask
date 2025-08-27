package Task1;

import java.util.InputMismatchException;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        while (true){
        try {
            Scanner sc = new Scanner(System.in);
            System.out.print("Write age: ");
            int age = sc.nextInt();

            if (age < 0) {
                throw new ArithmeticException("Write real age");
            }
        }catch (ArithmeticException e){
            System.out.println(e.getMessage());
        }catch (InputMismatchException e){
            System.out.println("Write age not name");
        }
    }
       }
}