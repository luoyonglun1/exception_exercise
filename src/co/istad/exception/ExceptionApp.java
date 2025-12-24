package co.istad.exception;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;





public class ExceptionApp {
    public static void main(String[] args) {
        try{
            System.out.print("Enter menu option : ");
            Scanner scanner = new Scanner(System.in);
            int op = Integer.parseInt(scanner.nextLine());
            Path path = null ;
            switch (op){
                case 1 -> path = Paths.get("src/co/istad/exception/data1.txt");
                case 2 -> path = Paths.get("src/co/istad/exception/data2.txt");
                default -> throw new IllegalStateException("Invalid menu option!");
            }
            String data = Files.readString(path);
            System.out.println("data is : " + data );
        }catch (IOException | NumberFormatException | IllegalStateException e){
            System.out.println(e.getClass().getSimpleName() + " : " + e.getMessage());
        }finally {
            System.out.println("I am finally block");
        }
    }
}
