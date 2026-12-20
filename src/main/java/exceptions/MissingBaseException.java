package exceptions;

public class MissingBaseException extends Exception {

    public MissingBaseException() {
        super("Не задано основание цилиндра");
    }
}
