package org.example;

import java.util.Scanner;

public class Main {
    static void main() {
        Scanner sc = new Scanner(System.in);

        System.out.println("TASK 1");

        System.out.print("Please enter your first name:");
        String name = sc.nextLine();
        String titlecaseName = name.substring(0, 1 );
        String firstChar = titlecaseName. toUpperCase();
        String otherChars = name.substring(1);
        otherChars = otherChars.toLowerCase();


        System.out.print("Please enter your last name:");
        String lastName = sc.nextLine();
        String titlecaseLastName = lastName.substring(0, 1 );
        String firstChar2 = titlecaseLastName. toUpperCase();
        String otherChars2 = lastName.substring(1);
        otherChars2 = otherChars2.toLowerCase();


        System.out.print("Please enter your gender:");
        String gender = sc.nextLine();
        String uppercaseGender = gender. toUpperCase();


        System.out.print("Please enter your age:");
        String age =sc.nextLine();


        System.out.print("Please enter your program:");
        String program = sc.nextLine();


        System.out.print("Please enter a decimal number with 5 digits after .:");
        double number = sc.nextDouble();


        System.out.printf("\nName: %s%s %s%s", firstChar, otherChars, firstChar2, otherChars2);
        System.out.printf("\nGender: %s", uppercaseGender);
        System.out.printf("\nAge: %s", age);
        System.out.printf("\nProgram: %s", program);
        System.out.printf("\nNumber: %.2f", number);

        System.out.println("\n\nTASK 2");

        //Original Price
        System.out.print("Please enter the original price:");
        double ogPrice = sc.nextDouble();

        //Discount Ratio
        System.out.print("Please enter the discount ratio:");
        double discRatio = sc.nextDouble();

        //Distance
        System.out.print("Please enter the distance:");
        double distance = sc.nextDouble();

        //Discounted Price
        double discPrice = discRatio / 100.0;
        double discFinalPrice = ogPrice - (ogPrice * discPrice);

        //Federal Tax
        double fedTax = discFinalPrice * 0.05;

        //Provincial Tax
        double provTax = discFinalPrice * 0.09975;

        //Deliver Fee
        double delivfee = 0;
        if (distance > 10) {
            double blocks = Math.ceil((distance - 10 ) / 10.0);
            delivfee = (blocks * 3);
        }

        //Final Price
        double finPrice = discFinalPrice + fedTax + provTax + delivfee;
        //Prints
        System.out.printf("\nOriginal Price: %s", ogPrice);
        System.out.printf("\nDiscount Ratio: %s%%" , discRatio);
        System.out.printf("\nDiscounted Price: %.2f", discFinalPrice);
        System.out.printf("\nFederal Tax: %.2f", fedTax);
        System.out.printf("\nProvincial Tax: %.2f", provTax);
        System.out.printf("\nDelivery Fee: %.2f", delivfee);
        System.out.printf("\nFinalPrice: %.2f", finPrice);


        System.out.println("\n\nTASK 3");
        System.out.print("Please enter a 4-digit Octal number:");
        int octInput = sc.nextInt();

        System.out.println("\nOctal Number:" + octInput);

        //Digits
        int d1 = octInput / 1000;
        int d2 = (octInput / 100) % 10;
        int d3 = (octInput / 10) % 10;
        int d4 = octInput % 10;

        //Weights
        int w1 = d1 * (int)Math.pow(8, 3);
        int w2 = d2 * (int)Math.pow(8, 2);
        int w3 = d3 * (int)Math.pow(8, 1);
        int w4 = d4 * (int)Math.pow(8, 0);

        //Prints
        System.out.println("\nFirst Digit: " + d1);
        System.out.println("Weighted First Digit: " + w1);
        System.out.println("Second Digit: " + d2);
        System.out.println("Weighted Second Digit: " + w2);
        System.out.println("Third Digit: " + d3);
        System.out.println("Weighted Third Digit: " + w3);
        System.out.println("Forth Digit: " + d4);
        System.out.println("Weighted Forth Digit: " + w4);

        int numDecimal = w1 + w2 + w3 + w4;
        System.out.println("\nDecimal Number: " + numDecimal);


        System.out.println("\nTASK 4");
        System.out.print("Please enter a website URL: ");
        sc.nextLine();
        String website = sc.nextLine();

        String lowercase = website.toLowerCase();
        int firstDot = lowercase.indexOf('.');
        int lastDot = lowercase.lastIndexOf('.');

        String heading = lowercase.substring(0, firstDot);
        String company = lowercase.substring(firstDot + 1, lastDot);
        String extension = lowercase.substring(lastDot + 1);

        System.out.printf("\nWebsite: %s", lowercase);
        System.out.printf("\nHeading: %s", heading);
        System.out.printf("\nCompany: %s", company);
        System.out.printf("\nExtension: %s", extension);
    }

    }

