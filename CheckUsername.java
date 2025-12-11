package com.codegnan.exceptions;

import java.util.Scanner;

class InvalidUsernameException extends Exception {
    public InvalidUsernameException() {
        super("InvalidUsernameException");
    }
}

public class CheckUsername {
	 public static String checkUsername(String username) throws InvalidUsernameException {
	        // null or "null" or length < 5 → invalid
	        if (username == null || username.equals("null") || username.length() < 5) {
	            throw new InvalidUsernameException();
	        }
	        return "Valid username";
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        String username = sc.nextLine();

	        try {
	            System.out.println(checkUsername(username));
	        } catch (InvalidUsernameException e) {
	            System.out.println(e.getMessage());
	        }
	    }

}
