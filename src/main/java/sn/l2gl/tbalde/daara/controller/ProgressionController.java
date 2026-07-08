package sn.l2gl.tbalde.daara.controller;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Optional;

import javax.swing.JOptionPane;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

import org.hibernate.Session;

import sn.l2gl.tbalde.daara.model.dao.ProgressionDao;
import sn.l2gl.tbalde.daara.model.dao.TalibeDao;
import sn.l2gl.tbalde.daara.model.models.Progression;
import sn.l2gl.tbalde.daara.model.models.Talibe;
import sn.l2gl.tbalde.daara.util.CsvExporter;
import sn.l2gl.tbalde.daara.util.HibernateUtil;
import sn.l2gl.tbalde.daara.view.ProgressionView;

public class ProgressionController implements IController<Progression> {

    private Session session;
    private ProgressionDao progressionDao;
    private TalibeDao talibeDao;
    private ProgressionView vue;

    public ProgressionController(ProgressionView vue) {
        this.vue = vue;
        this.session = HibernateUtil.getSessionFactory().openSession();

        this.progressionDao = new ProgressionDao(session);
        this.talibeDao = new TalibeDao(session);

        chargerTalibes();
        initListeners();
        rafraichir();
    }

    private void chargerTalibes() {
        List<Talibe> talibes = talibeDao.listerTous();
        vue.chargerTalibes(talibes);
    }

    private void initListeners() {

        vue.getBtnEnregistrer().addActionListener(e -> enregistrer());

        vue.getBtnSupprimer().addActionListener(e -> supprimer());

        vue.getBtnRechercher().addActionListener(e -> rechercher());

        vue.getBtnToutAfficher().addActionListener(e -> rafraichir());

        vue.getBtnExporter().addActionListener(e -> exporter());

        vue.getBtnNouveau().addActionListener(e -> vue.reinitialiser());

        vue.getTblProgressions()
                .getSelectionModel()
                .addListSelectionListener(new ListSelectionListener() {

                    @Override
                    public void valueChanged(ListSelectionEvent e) {

                        int row = vue.getSelectedRow();

                        if (row != -1) {

                            Long id = Long.parseLong(
                                    vue.getTblProgressions()
                                            .getValueAt(row, 0)
                                            .toString());

                            Optional<Progression> progression = progressionDao.trouver(id);

                            progression.ifPresent(p -> vue.remplir(p));
                        }
                    }
                });
    }

    @Override
    public void enregistrer() {

        try {
            String sourate = vue.getTxtSourate().getText().trim();

            String versetsStr = vue.getTxtNombreVersets().getText().trim();

            String dateStr = vue.getTxtDateEvaluation().getText().trim();

            String appreciation = vue.getTxtAppreciation().getText().trim();

            String matriculeTalibe = vue.getCbTalibe().getSelectedItem().toString();

            if (sourate.isEmpty()
                    || versetsStr.isEmpty()
                    || dateStr.isEmpty()) {

                JOptionPane.showMessageDialog(
                        vue,
                        "Tous les champs obligatoires");
                return;
            }

            Integer nombreVersets = Integer.parseInt(versetsStr);

            java.time.LocalDate dateEvaluation = java.time.LocalDate.parse(dateStr);

            Talibe talibe = talibeDao.trouver(matriculeTalibe)
                    .orElseThrow(() -> new RuntimeException("Talibé introuvable"));

            Progression progression = new Progression(
                    null,
                    sourate,
                    nombreVersets,
                    dateEvaluation,
                    appreciation,
                    talibe);

            progressionDao.inserer(progression);

            JOptionPane.showMessageDialog(
                    vue,
                    "Progression enregistrée");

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
                    "Sélectionnez une progression");
            return;
        }

        Long id = Long.parseLong(
                vue.getTblProgressions()
                        .getValueAt(row, 0)
                        .toString());

        progressionDao.supprimer(id);

        JOptionPane.showMessageDialog(
                vue,
                "Progression supprimée");

        vue.reinitialiser();
        rafraichir();
    }

    @Override
    public void rechercher() {

        String idStr = vue.getTxtRecherche().getText().trim();

        if (idStr.isEmpty()) {
            JOptionPane.showMessageDialog(
                    vue,
                    "Entrez un ID");
            return;
        }

        Long id = Long.parseLong(idStr);

        Optional<Progression> progression = progressionDao.trouver(id);

        if (progression.isPresent()) {
            vue.remplir(progression.get());
        } else {
            JOptionPane.showMessageDialog(
                    vue,
                    "Progression introuvable");
        }
    }

    @Override
    public List<Progression> listerTous() {
        return progressionDao.listerTous();
    }

    @Override
    public void exporter() {
        // À implémenter avec CsvExporter
        File dossier = new File("rapport");

        if (!dossier.exists()) {
            dossier.mkdirs();
        }

        File fichier = new File(dossier, "progressions.csv");

        try {
            CsvExporter.exporterProgressions(fichier, progressionDao.listerTous());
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
        vue.afficher(progressionDao.listerTous());
    }
}