package sn.l2gl.tbalde.daara.exception;

public class ClasseIntrouvableException extends DaaraException {
    public ClasseIntrouvableException(String matricule) {
        super("Aucune classe pour le matricule : " + matricule);
    }
}
