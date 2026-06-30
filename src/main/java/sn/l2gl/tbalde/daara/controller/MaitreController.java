package sn.l2gl.tbalde.daara.controller;

import java.util.List;
import java.util.Optional;

import javax.swing.JOptionPane;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

import org.hibernate.Session;

import sn.l2gl.tbalde.daara.model.dao.MaitreDao;
import sn.l2gl.tbalde.daara.model.models.Maitre;
import sn.l2gl.tbalde.daara.util.HibernateUtil;
import sn.l2gl.tbalde.daara.view.MaitreView;

public class MaitreController implements IController<Maitre> {

    private Session session;
    private MaitreDao maitreDao;
    private MaitreView vue;

    public MaitreController(MaitreView vue) {
        this.vue = vue;
        this.session = HibernateUtil.getSessionFactory().openSession();
        this.maitreDao = new MaitreDao(session);

        initListeners();
        rafraichir();
    }

    private void initListeners() {

        vue.getBtnEnregistrer().addActionListener(e -> enregistrer());

        vue.getBtnSupprimer().addActionListener(e -> supprimer());

        vue.getBtnRechercher().addActionListener(e -> rechercher());

        vue.getBtnToutAfficher().addActionListener(e -> rafraichir());

        vue.getBtnNouveau().addActionListener(e -> vue.reinitialiser());

        vue.getTblMaitres()
                .getSelectionModel()
                .addListSelectionListener(new ListSelectionListener() {

                    @Override
                    public void valueChanged(ListSelectionEvent e) {

                        int row = vue.getSelectedRow();

                        if (row != -1) {
                            String matricule = vue.getTblMaitres()
                                    .getValueAt(row, 0)
                                    .toString();

                            Optional<Maitre> maitre = maitreDao.trouver(matricule);

                            maitre.ifPresent(m -> vue.remplir(m));
                        }
                    }
                });
    }

    @Override
    public void enregistrer() {

        try {
            String matricule = vue.getTxtMatricule().getText().trim();
            String nomComplet = vue.getTxtNomComplet().getText().trim();
            String telephone = vue.getTxtTelephone().getText().trim();

            if (matricule.isEmpty() || nomComplet.isEmpty()) {
                JOptionPane.showMessageDialog(
                        vue,
                        "Matricule et Nom complet obligatoires");
                return;
            }

            Maitre maitre = new Maitre(
                    matricule,
                    nomComplet,
                    telephone);

            Optional<Maitre> existant = maitreDao.trouver(matricule);

            if (existant.isPresent()) {
                maitreDao.modifier(maitre);
                JOptionPane.showMessageDialog(vue, "Maitre modifié");
            } else {
                maitreDao.inserer(maitre);
                JOptionPane.showMessageDialog(vue, "Maitre ajouté");
            }

            vue.reinitialiser();
            rafraichir();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                    vue,
                    e.getMessage());
        }
    }

    @Override
    public void supprimer() {

        int row = vue.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(
                    vue,
                    "Sélectionnez un maître");
            return;
        }

        String matricule = vue.getTblMaitres()
                .getValueAt(row, 0)
                .toString();

        maitreDao.supprimer(matricule);

        JOptionPane.showMessageDialog(vue, "Maitre supprimé");

        vue.reinitialiser();
        rafraichir();
    }

    @Override
    public void rechercher() {

        String matricule = vue.getTxtRecherche().getText().trim();

        if (matricule.isEmpty()) {
            JOptionPane.showMessageDialog(vue, "Entrez un matricule");
            return;
        }

        Optional<Maitre> maitre = maitreDao.trouver(matricule);

        if (maitre.isPresent()) {
            vue.remplir(maitre.get());
        } else {
            JOptionPane.showMessageDialog(vue, "Maitre introuvable");
        }
    }

    @Override
    public List<Maitre> listerTous() {
        return maitreDao.listerTous();
    }

    @Override
    public void exporter() {
        // On l’implémentera après avec CsvExporter
    }

    @Override
    public void rafraichir() {
        vue.afficher(maitreDao.listerTous());
    }
}