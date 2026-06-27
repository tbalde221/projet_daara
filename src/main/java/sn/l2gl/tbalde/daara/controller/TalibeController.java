package sn.l2gl.tbalde.daara.controller;

import java.time.LocalDate;

import org.hibernate.Session;

import sn.l2gl.tbalde.daara.model.dao.TalibeDao;
import sn.l2gl.tbalde.daara.model.models.Classe;
import sn.l2gl.tbalde.daara.model.models.Talibe;
import sn.l2gl.tbalde.daara.util.HibernateUtil;
import sn.l2gl.tbalde.daara.view.TalibeView;

public class TalibeController {
    private Session session = HibernateUtil.getSessionFactory().openSession();
    private final TalibeDao dao = new TalibeDao(session);
    private final TalibeView vue;
    private Talibe enCours; // null = création, sinon = modification

    public TalibeController(TalibeView vue) {
        this.vue = vue;
        vue.getBoutonChercher().addActionListener(e -> rechercher());
        vue.getBoutonEnregistrer().addActionListener(e -> enregistrer());
        vue.getBoutonSupprimer().addActionListener(e -> supprimer());
        vue.getBoutonExporter().addActionListener(e -> exporter()); // CSV
        rafraichir();
    }
    // enregistrer() : valide, puis dao.inserer(...) ou dao.modifier(...)
    // capture XDejaExistant / XIntrouvable et affiche un message
    // supprimer() : confirme, dao.supprimer(...),
    // capture SuppressionImpossibleException

    private void rafraichir() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'rafraichir'");
    }

    private Object exporter() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'exporter'");
    }

    private Object supprimer() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'supprimer'");
    }

    private void enregistrer() {
        String matricule = vue.getChampMatricule().getText();
        String prenom = vue.getChampPrenom().getText();
        String nom = vue.getChampNom().getText();
        LocalDate dateNaissance = LocalDate.parse(vue.getChampDateNaissance().getText());
        String nomTuteur = vue.getChampNomTuteur().getText();
        String telephoneTuteur = vue.getChampTelephoneTuteur().getText();
        Classe classe = (Classe) vue.getComboClasse().getSelectedItem();
        Talibe talibe = new Talibe(matricule, prenom, nom, dateNaissance, nomTuteur, telephoneTuteur, classe);
        dao.inserer(talibe);
        // return null;
    }

    private Object rechercher() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'rechercher'");
    }
}
