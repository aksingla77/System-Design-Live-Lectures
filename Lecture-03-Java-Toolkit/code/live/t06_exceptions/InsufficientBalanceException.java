package t06_exceptions;

class InsufficientBalanceException extends Exception {

    InsufficientBalanceException(double needed, double available) {
        super("Need Rs " + needed + ", have Rs " + available);
    }
}
