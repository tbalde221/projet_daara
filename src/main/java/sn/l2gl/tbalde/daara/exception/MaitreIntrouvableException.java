package sn.l2gl.tbalde.daara.exception;

public class MaitreIntrouvableException extends DaaraException {
    public MaitreIntrouvableException(String matricule) {
        super("Aucun maitre pour le matricule : " + matricule);
    }
}
