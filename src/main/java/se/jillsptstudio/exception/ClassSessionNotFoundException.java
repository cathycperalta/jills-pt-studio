package se.jillsptstudio.exception;

public class ClassSessionNotFoundException extends RuntimeException {
    public ClassSessionNotFoundException() {

        super("Passet finns inte.");
    }
}
