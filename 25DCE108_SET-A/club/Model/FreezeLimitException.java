package club.model;

public class FreezeLimitException extends Exception {
    public FreezeLimitException(int days) {
        super("Freeze limit exceeded: only " + days + " day(s) left");
    }
}