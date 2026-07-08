package sn.l2gl.tbalde.daara.controller;

import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import javax.swing.JOptionPane;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

import org.hibernate.Session;

import sn.l2gl.tbalde.daara.model.dao.ClasseDao;
import sn.l2gl.tbalde.daara.model.dao.TalibeDao;
import sn.l2gl.tbalde.daara.model.models.Classe;
import sn.l2gl.tbalde.daara.model.models.Talibe;
import sn.l2gl.tbalde.daara.util.CsvExporter;
import sn.l2gl.tbalde.daara.util.HibernateUtil;
import sn.l2gl.tbalde.daara.view.TalibeView;

public class TalibeController implements IController<Talibe> {

    private Session session;
    private TalibeDao talibeDao;
    private ClasseDao classeDao;
    private TalibeView vue;

    public TalibeController(TalibeView vue) {
        this.vue = vue;
        this.session = HibernateUtil.getSessionFactory().openSession();

        this.talibeDao = new TalibeDao(session);
        this.classeDao = new ClasseDao(session);

        chargerClasses();
        initListeners();
        rafraichir();
    }

    private void chargerClasses() {
        List<Classe> classes = classeDao.listerTous();
        vue.chargerClasses(classes);
    }

    private void initListeners() {

        vue.getBtnEnregistrer().addActionListener(e -> enregistrer());

        vue.getBtnSupprimer().addActionListener(e -> supprimer());

        vue.getBtnRechercher().addActionListener(e -> rechercher());

        vue.getBtnToutAfficher().addActionListener(e -> rafraichir());

        vue.getBtnExporter().addActionListener(e -> exporter());

        vue.getBtnNouveau().addActionListener(e -> vue.reinitialiser());

        vue.getTblTalibes()
                .getSelectionModel()
                .addListSelectionListener(new ListSelectionListener() {

                    @Override
                    public void valueChanged(ListSelectionEvent e) {

                        int row = vue.getSelectedRow();

                        if (row != -1) {

                            String matricule = vue.getTblTalibes()
                                    .getValueAt(row, 0)
                                    .toString();

                            Optional<Talibe> talibe = talibeDao.trouver(matricule);

                            talibe.ifPresent(t -> vue.remplir(t));
                        }
                    }
                });
    }

    @Override
    public void enregistrer() {

        try {
            String matricule = vue.getTxtMatricule().getText().trim();
            String prenom = vue.getTxtPrenom().getText().trim();
            String nom = vue.getTxtNom().getText().trim();
            String dateStr = vue.getTxtDateNaissance().getText().trim();
            String nomTuteur = vue.getTxtNomTuteur().getText().trim();
            String telephone = vue.getTxtTelephoneTuteur().getText().trim();

            String codeClasse = vue.getCbClasse().getSelectedItem().toString();

            if (matricule.isEmpty() || prenom.isEmpty() || nom.isEmpty()) {
                JOptionPane.showMessageDialog(
                        vue,
                        "Matricule, prénom et nom obligatoires");
                return;
            }

            LocalDate dateNaissance = LocalDate.parse(dateStr);

            Classe classe = classeDao.trouver(codeClasse)
                    .orElseThrow(() -> new RuntimeException("Classe introuvable"));

            Talibe talibe = new Talibe(
                    matricule,
                    prenom,
                    nom,
                    dateNaissance,
                    nomTuteur,
                    telephone,
                    classe);

            Optional<Talibe> existant = talibeDao.trouver(matricule);

            if (existant.isPresent()) {
                talibeDao.modifier(talibe);
                JOptionPane.showMessageDialog(vue, "Talibé modifié");
            } else {
                talibeDao.inserer(talibe);
                JOptionPane.showMessageDialog(vue, "Talibé ajouté");
            }

            vue.reinitialiser();
            rafraichir();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(vue, e.getMessage());
        }
    }

    @Override
    public void supprimer() {

        int row = vue.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(
                    vue,
                    "Sélectionnez un talibé");
            return;
        }

        String matricule = vue.getTblTalibes()
                .getValueAt(row, 0)
                .toString();

        talibeDao.supprimer(matricule);

        JOptionPane.showMessageDialog(vue, "Talibé supprimé");

        vue.reinitialiser();
        rafraichir();
    }

    @Override
    public void rechercher() {

        String matricule = vue.getTxtRecherche().getText().trim();

        if (matricule.isEmpty()) {
            JOptionPane.showMessageDialog(
                    vue,
                    "Entrez le nom du talibé");
            return;
        }

        List<Talibe> talibes = talibeDao.findByName(matricule);

        if (!talibes.isEmpty()) {
            vue.afficher(talibes);
        } else {
            JOptionPane.showMessageDialog(
                    vue,
                    "Talibé introuvable");
        }
        if (talibes.size() == 1) {
            vue.remplir(talibes.get(0));
        }
    }

    @Override
    public List<Talibe> listerTous() {
        return talibeDao.listerTous();
    }

    @Override
    public void exporter() {
        // A implémenter avec CsvExporter
        File dossier = new File("rapport");

        if (!dossier.exists()) {
            dossier.mkdirs();
        }

        File fichier = new File(dossier, "talibes.csv");

        try {
            CsvExporter.exporterTalibes(fichier, talibeDao.listerTous());
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

        JOptionPane.showMessageDialog(
                vue,
                "Export effectué avec succès !\nFichier : " + fichier.getAbsolutePath());
    }

    @Override
    public void rafraichir() {
        vue.afficher(talibeDao.listerTous());
    }
}
