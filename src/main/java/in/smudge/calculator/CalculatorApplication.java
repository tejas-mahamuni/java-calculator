package in.smudge.calculator;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Scanner;

@SpringBootApplication
public class CalculatorApplication {

    public static void main(String[] args) {
        SpringApplication.run(CalculatorApplication.class, args);

        Scanner scanner = new Scanner(System.in);

        do {
            System.out.println("====== Menu Calculator =====");
            System.out.println("1. Addition");
            System.out.println("2. Subtraction");
            System.out.println("3. Multiply");
            System.out.println("4. Divide");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();

            switch (choice) {
                case 1 -> {
                    Operation ops = new Addition();
                    System.out.print("Enter A, B: ");
                    double a = scanner.nextDouble();
                    double b = scanner.nextDouble();

                    System.out.println("Result: " + ops.doOps(a, b));
                }

                case 2 -> {
                    Operation ops = new Subtraction();
                    System.out.print("Enter A, B: ");
                    double a = scanner.nextDouble();
                    double b = scanner.nextDouble();

                    System.out.println("Result: " + ops.doOps(a, b));
                }

                case 3 -> {
                    Operation ops = new Multiply();
                    System.out.print("Enter A, B: ");
                    double a = scanner.nextDouble();
                    double b = scanner.nextDouble();

                    System.out.println("Result: " + ops.doOps(a, b));
                }

                case 4 -> {
                    Operation ops = new Divide();
                    System.out.print("Enter A, B: ");
                    double a = scanner.nextDouble();
                    double b = scanner.nextDouble();

                    System.out.println("Result: " + ops.doOps(a, b));
                }
                case 0 -> {
                    System.exit(0);
                }
            }
        }while (true);
    }

}
