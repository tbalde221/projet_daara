package sn.l2gl.tbalde.daara.exception;

public class ProgressionIntrouvableException extends DaaraException {
    public ProgressionIntrouvableException(Long id) {
        super("Aucune progression pour l'élève d'id : " + id);
    }
}
