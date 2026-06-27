package sn.l2gl.tbalde.daara.exception;

public class MaitreDejaExistantException extends DaaraException {
    public MaitreDejaExistantException(String matricule) {
        super("Ce maitre existe deja: " + matricule);
    }
}
