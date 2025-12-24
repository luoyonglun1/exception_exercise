package co.istad.throwwException;

public class ScoreFormatException extends Exception{
    public  ScoreFormatException() {
        super();
    }

    public ScoreFormatException(String message){
        super(message);
    }
}
