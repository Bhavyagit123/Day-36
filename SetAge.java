package com.codegnan.exceptions;

import java.util.Scanner;

class InvalidAgeException extends Exception {
    public InvalidAgeException() {
        super("InvalidAgeException");
    }
}

public class SetAge {
	public static String setAge(int age) throws InvalidAgeException {
        if (age < 0 || age > 150) {
            throw new InvalidAgeException();
        }
        return "Age set";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int age = sc.nextInt();

        try {
            System.out.println(setAge(age));
        } catch (InvalidAgeException e) {
            System.out.println(e.getMessage());
        }
    }

}
