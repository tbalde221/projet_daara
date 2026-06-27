package sn.l2gl.tbalde.daara.exception;

public class ClasseDejaExistanteException extends DaaraException {
    public ClasseDejaExistanteException(String matricule) {
        super("Cette classe existe deja: " + matricule);
    }
}
