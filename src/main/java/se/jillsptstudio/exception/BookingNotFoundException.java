package se.jillsptstudio.exception;

public class BookingNotFoundException extends  RuntimeException{

    public BookingNotFoundException() {
        super("Bokningen finns inte.");
    }
}
