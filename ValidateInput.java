package com.codegnan.exceptions;

import java.util.Scanner;

class InvalidInputException extends RuntimeException {
    public InvalidInputException() {
        super("InvalidInputException");
    }
}

public class ValidateInput {
	public static String validateInput(String input) {
        // When input equals the literal string "null", treat it as actual null
        if (input == null || input.equals("null") || input.trim().isEmpty()) {
            throw new InvalidInputException();
        }
        return "Valid";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();

        try {
            System.out.println(validateInput(input));
        } catch (InvalidInputException e) {
            System.out.println(e.getMessage());
        }
    }

}
