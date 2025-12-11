package com.codegnan.exceptions;

import java.util.Scanner;

class InvalidScoreException extends Exception {
    public InvalidScoreException() {
        super("InvalidScoreException");
    }
}

public class SetScore {
	public static String setScore(int score) throws InvalidScoreException {
        if (score < 0 || score > 100) {
            throw new InvalidScoreException();
        }
        return "Score set";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int score = sc.nextInt();

        try {
            System.out.println(setScore(score));
        } catch (InvalidScoreException e) {
            System.out.println(e.getMessage());
        }
    }

}
