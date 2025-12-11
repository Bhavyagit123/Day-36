package com.codegnan.exceptions;

import java.util.Scanner;

class InvalidEmailException extends Exception {
    public InvalidEmailException() {
        super("InvalidEmailException");
    }
}

public class CheckEmail {
	public static String checkEmail(String email) throws InvalidEmailException {
        // treat literal "null" as actual null
        if (email == null || email.equals("null") || !email.contains("@")) {
            throw new InvalidEmailException();
        }
        return "Valid email";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String email = sc.nextLine();

        try {
            System.out.println(checkEmail(email));
        } catch (InvalidEmailException e) {
            System.out.println(e.getMessage());
        }
    }

}
