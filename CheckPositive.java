package com.codegnan.exceptions;

import java.util.Scanner;

class NegativeNumberException extends Exception {
    public NegativeNumberException() {
        super("NegativeNumberException");
    }
}

public class CheckPositive {
	public static String checkPositive(int num) throws NegativeNumberException {
        if (num < 0) {
            throw new NegativeNumberException();
        }
        return "Positive";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        
        try {
            System.out.println(checkPositive(num));
        } catch (NegativeNumberException e) {
            System.out.println(e.getMessage());
        }
    }

}
