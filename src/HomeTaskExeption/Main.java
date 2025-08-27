package HomeTaskExeption;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            try {
                System.out.println("\nФигура танда");
                System.out.println("1 - Параллелепипед");
                System.out.println("2 - Цилиндр");
                int choice = scanner.nextInt();


                if (choice == 1) {
                    System.out.print("Длина (см): ");
                    int length = scanner.nextInt();

                    System.out.print("Ширина (см): ");
                    int width = scanner.nextInt();

                    System.out.print("Высота (см): ");
                    int height = scanner.nextInt();

                    Parallelepiped p = new Parallelepiped(length, width, height);
                    System.out.println("Аянты: " + p.getArea() + " см квадрат");
                    System.out.println("Колому: " + p.getVolume() + " см куб");

                } else if (choice == 2) {
                    System.out.print("Радиус (см): ");
                    int radius = scanner.nextInt();

                    System.out.print("Высота (см): ");
                    int height = scanner.nextInt();

                    Cylinder c = new Cylinder(radius, height);
                    System.out.println("Аянты: " + Math.round(c.getArea()) + " см квадрат");
                    System.out.println("Колому: " + Math.round(c.getVolume()) + " см куб");

                } else {
                    System.out.println("Мындай фигура жок!");
                }

            } catch (InputMismatchException e) {
                System.out.println("Сандарды туура жаз!");
                scanner.nextLine();
            } catch (IllegalArgumentException e) {
                System.out.println( e.getMessage());
            } catch (Exception e) {
                System.out.println("Ката " + e.getMessage());
            }
        }
    }
    }


