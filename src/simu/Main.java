package simu;

import java.util.Scanner;
import simu.model.MyEngine;
import simu.model.SimulationSettings;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        SimulationSettings settings = new SimulationSettings();

        settings.setEndTime(readPositive(input, "Arrival period in minutes: "));

        double min = readPositive(input, "Minimum arrival interval: ");
        double max = readMaximum(input, "Maximum arrival interval: ", min);
        settings.setArrival(min, max);

        String[] names = {
                "Payment", "Washing", "Interior cleaning", "Waxing"
        };

        for (int i = 0; i < names.length; i++) {
            min = readPositive(input, names[i] + " minimum service time: ");
            max = readMaximum(input, names[i] + " maximum service time: ", min);
            settings.setService(i, min, max);
        }

        int interior = readPercent(input, "Interior package percentage: ");
        int wax = readPercent(input, "Wax package percentage: ");

        while (interior + wax > 100) {
            System.out.println("The combined percentage must be at most 100.");
            interior = readPercent(input, "Interior package percentage: ");
            wax = readPercent(input, "Wax package percentage: ");
        }

        settings.setPackages(interior, wax);
        System.out.println("Basic package percentage: " + (100 - interior - wax));

        input.close();

        MyEngine engine = new MyEngine(settings);
        engine.start();
    }

    private static double readPositive(Scanner input, String prompt) {
        while (true) {
            System.out.print(prompt);

            if (input.hasNextDouble()) {
                double num = input.nextDouble();

                if (num > 0 && num <= Double.MAX_VALUE) {
                    return num;
                }
            } else {
                input.next();
            }

            System.out.println("Enter a positive finite number.");
        }
    }

    private static double readMaximum(Scanner input, String prompt, double min) {
        double max = readPositive(input, prompt);

        while (max < min) {
            System.out.println("The maximum must be at least the minimum.");
            max = readPositive(input, prompt);
        }

        return max;
    }

    private static int readPercent(Scanner input, String prompt) {
        while (true) {
            System.out.print(prompt);

            if (input.hasNextInt()) {
                int num = input.nextInt();

                if (num >= 0 && num <= 100) {
                    return num;
                }
            } else {
                input.next();
            }

            System.out.println("Enter a whole number from 0 to 100.");
        }
    }
}