package sn.l2gl.tbalde.daara.exception;

public class DaaraException extends RuntimeException {
    private String message;

    public DaaraException(String message) {
        this.message = message;
    }

    @Override
    public String toString() {
        return message;
    }
}
