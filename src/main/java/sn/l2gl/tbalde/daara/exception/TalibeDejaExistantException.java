package sn.l2gl.tbalde.daara.exception;

public class TalibeDejaExistantException extends DaaraException {
    public TalibeDejaExistantException(String matricule) {
        super("Ce talibe existe deja: " + matricule);
    }
}
