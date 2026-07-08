package sn.l2gl.tbalde.daara.controller;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Optional;

import javax.swing.JOptionPane;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

import org.hibernate.Session;

import sn.l2gl.tbalde.daara.model.dao.ClasseDao;
import sn.l2gl.tbalde.daara.model.dao.MaitreDao;
import sn.l2gl.tbalde.daara.model.models.Classe;
import sn.l2gl.tbalde.daara.model.models.Maitre;
import sn.l2gl.tbalde.daara.util.CsvExporter;
import sn.l2gl.tbalde.daara.util.HibernateUtil;
import sn.l2gl.tbalde.daara.view.ClasseView;

public class ClasseController implements IController<Classe> {

    private Session session;
    private ClasseDao classeDao;
    private MaitreDao maitreDao;
    private ClasseView vue;

    public ClasseController(ClasseView vue) {
        this.vue = vue;
        this.session = HibernateUtil.getSessionFactory().openSession();

        this.classeDao = new ClasseDao(session);
        this.maitreDao = new MaitreDao(session);

        chargerMaitres();
        initListeners();
        rafraichir();
    }

    private void chargerMaitres() {
        List<Maitre> maitres = maitreDao.listerTous();
        vue.chargerMaitres(maitres);
    }

    private void initListeners() {

        vue.getBtnEnregistrer().addActionListener(e -> enregistrer());

        vue.getBtnSupprimer().addActionListener(e -> supprimer());

        vue.getBtnRechercher().addActionListener(e -> rechercher());

        vue.getBtnToutAfficher().addActionListener(e -> rafraichir());

        vue.getBtnNouveau().addActionListener(e -> vue.reinitialiser());

        vue.getBtnExporter().addActionListener(e -> exporter());

        vue.getTblClasses()
                .getSelectionModel()
                .addListSelectionListener(new ListSelectionListener() {

                    @Override
                    public void valueChanged(ListSelectionEvent e) {

                        int row = vue.getSelectedRow();

                        if (row != -1) {

                            String codeClasse = vue.getTblClasses()
                                    .getValueAt(row, 0)
                                    .toString();

                            Optional<Classe> classe = classeDao.trouver(codeClasse);

                            classe.ifPresent(c -> vue.remplir(c));
                        }
                    }
                });
    }

    @Override
    public void enregistrer() {

        try {
            String codeClasse = vue.getTxtCodeClasse().getText().trim();
            String libelle = vue.getTxtLibelle().getText().trim();

            String niveauStr = vue.getCbNiveau().getSelectedItem().toString();

            String matriculeMaitre = vue.getCbMaitre().getSelectedItem().toString();

            if (codeClasse.isEmpty() || libelle.isEmpty()) {
                JOptionPane.showMessageDialog(
                        vue,
                        "Code classe et libellé obligatoires");
                return;
            }

            Maitre maitre = maitreDao.trouver(matriculeMaitre)
                    .orElseThrow(() -> new RuntimeException("Maitre introuvable"));

            Classe classe = new Classe(
                    codeClasse,
                    libelle,
                    Enum.valueOf(
                            sn.l2gl.tbalde.daara.enums.Niveau.class,
                            niveauStr),
                    maitre);

            Optional<Classe> existante = classeDao.trouver(codeClasse);

            if (existante.isPresent()) {
                classeDao.modifier(classe);
                JOptionPane.showMessageDialog(vue, "Classe modifiée");
            } else {
                classeDao.inserer(classe);
                JOptionPane.showMessageDialog(vue, "Classe ajoutée");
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
                    "Sélectionnez une classe");
            return;
        }

        String codeClasse = vue.getTblClasses()
                .getValueAt(row, 0)
                .toString();

        classeDao.supprimer(codeClasse);

        JOptionPane.showMessageDialog(vue, "Classe supprimée");

        vue.reinitialiser();
        rafraichir();
    }

    @Override
    public void rechercher() {

        String codeClasse = vue.getTxtRecherche().getText().trim();

        if (codeClasse.isEmpty()) {
            JOptionPane.showMessageDialog(
                    vue,
                    "Entrez un libellé de classe");
            return;
        }

        List<Classe> classes = classeDao.findByName(codeClasse);

        if (!classes.isEmpty()) {
            vue.afficher(classes);
        } else {
            JOptionPane.showMessageDialog(
                    vue,
                    "Classe introuvable");
        }
        if (classes.size() == 1) {
            vue.remplir(classes.get(0));
        }
    }

    @Override
    public List<Classe> listerTous() {
        return classeDao.listerTous();
    }

    @Override
    public void exporter() {
        // À implémenter avec CsvExporter
        File dossier = new File("rapport");

        if (!dossier.exists()) {
            dossier.mkdirs();
        }

        File fichier = new File(dossier, "classes.csv");

        try {
            CsvExporter.exporterClasses(fichier, classeDao.listerTous());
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
        vue.afficher(classeDao.listerTous());
    }
}