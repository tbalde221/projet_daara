package sn.l2gl.tbalde.daara.exception;

public class ProgressionInvalideException extends DaaraException {

    public ProgressionInvalideException(Long id) {
        super("Progression invalide pour l'élève d'id : " + id);

    }

}
