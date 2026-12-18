package se.jillsptstudio.exception;

public class CapacityExceededException extends RuntimeException {
    public CapacityExceededException() {

        super("Det finns tyvärr inga lediga platser kvar.");
    }
}
