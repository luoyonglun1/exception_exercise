package co.istad.throwwException;

import java.util.Scanner;

public class ScoreProgram {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try{
            System.out.print("Enter your score :");
            Double score = Double.parseDouble(scanner.nextLine());
            validatioinScore(score);
            System.out.println("Score : " + score);
        } catch (ScoreFormatException e) {
            System.out.println("Format : " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("NUM_FORMAT:" + e.getMessage());
        }

    }
    private static void  validatioinScore(Double score) throws  ScoreFormatException{
       if(score < 0 || score > 100)
           throw new ScoreFormatException("invalid score...!");

    }
}
