package t06_exceptions;

class ItemNotFoundException extends RuntimeException {

    ItemNotFoundException(String name) {
        super(name + " is not on the menu");
    }
}
