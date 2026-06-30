package sn.l2gl.tbalde.daara.view;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

import lombok.Getter;
import sn.l2gl.tbalde.daara.enums.Niveau;
import sn.l2gl.tbalde.daara.model.models.Classe;
import sn.l2gl.tbalde.daara.model.models.Maitre;

@Getter
public class ClasseView extends JPanel {

    // Champs
    private JTextField txtCodeClasse;
    private JTextField txtLibelle;
    private JTextField txtRecherche;

    // ComboBox
    private JComboBox<Niveau> cbNiveau;
    private JComboBox<String> cbMaitre;

    // Boutons
    private JButton btnNouveau;
    private JButton btnEnregistrer;
    private JButton btnSupprimer;
    private JButton btnRechercher;
    private JButton btnToutAfficher;
    private JButton btnExporter;

    // Tableau
    private JTable tblClasses;
    private DefaultTableModel modelTable;

    public ClasseView() {

        setLayout(new BorderLayout(10, 10));

        // -----------------------------------
        // Recherche
        // -----------------------------------
        JPanel panelRecherche = new JPanel(new FlowLayout(FlowLayout.LEFT));

        panelRecherche.add(new JLabel("Recherche :"));

        txtRecherche = new JTextField(20);
        panelRecherche.add(txtRecherche);

        btnRechercher = new JButton("Rechercher");
        btnToutAfficher = new JButton("Tout afficher");

        panelRecherche.add(btnRechercher);
        panelRecherche.add(btnToutAfficher);

        add(panelRecherche, BorderLayout.NORTH);

        // -----------------------------------
        // Tableau
        // -----------------------------------
        String[] colonnes = {
                "Code",
                "Libellé",
                "Niveau",
                "Maître"
        };

        modelTable = new DefaultTableModel(colonnes, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tblClasses = new JTable(modelTable);
        tblClasses.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        add(new JScrollPane(tblClasses), BorderLayout.CENTER);

        // -----------------------------------
        // Formulaire
        // -----------------------------------
        JPanel panelFormulaire = new JPanel(new GridLayout(10, 1, 5, 5));
        panelFormulaire.setBorder(
                BorderFactory.createTitledBorder("Informations de la classe"));

        panelFormulaire.add(new JLabel("Code classe"));

        txtCodeClasse = new JTextField();
        panelFormulaire.add(txtCodeClasse);

        panelFormulaire.add(new JLabel("Libellé"));

        txtLibelle = new JTextField();
        panelFormulaire.add(txtLibelle);

        panelFormulaire.add(new JLabel("Niveau"));

        cbNiveau = new JComboBox<>(Niveau.values());
        panelFormulaire.add(cbNiveau);

        panelFormulaire.add(new JLabel("Maître"));

        cbMaitre = new JComboBox<>();
        panelFormulaire.add(cbMaitre);

        btnNouveau = new JButton("Nouveau");
        btnEnregistrer = new JButton("Enregistrer");
        btnSupprimer = new JButton("Supprimer");

        JPanel panelBoutons = new JPanel();

        panelBoutons.add(btnNouveau);
        panelBoutons.add(btnEnregistrer);
        panelBoutons.add(btnSupprimer);

        panelFormulaire.add(panelBoutons);

        add(panelFormulaire, BorderLayout.EAST);

        // -----------------------------------
        // Export
        // -----------------------------------
        JPanel panelBas = new JPanel(new FlowLayout(FlowLayout.RIGHT));

        btnExporter = new JButton("Exporter CSV");

        panelBas.add(btnExporter);

        add(panelBas, BorderLayout.SOUTH);
    }

    /**
     * Affiche les classes dans le tableau
     */
    public void afficher(List<Classe> classes) {

        modelTable.setRowCount(0);

        for (Classe c : classes) {

            modelTable.addRow(new Object[] {
                    c.getCodeClasse(),
                    c.getLibelle(),
                    c.getNiveau(),
                    c.getMaitre() != null ? c.getMaitre().getNomComplet() : ""
            });

        }
    }

    /**
     * Remplit le formulaire avec une classe
     */
    public void remplir(Classe classe) {

        txtCodeClasse.setText(classe.getCodeClasse());
        txtLibelle.setText(classe.getLibelle());

        if (classe.getNiveau() != null) {
            cbNiveau.setSelectedItem(classe.getNiveau());
        }

        if (classe.getMaitre() != null) {
            cbMaitre.setSelectedItem(
                    classe.getMaitre().getMatricule());
        }

        txtCodeClasse.setEditable(false);
    }

    /**
     * Réinitialise le formulaire
     */
    public void reinitialiser() {

        txtCodeClasse.setText("");
        txtLibelle.setText("");
        txtRecherche.setText("");

        if (cbNiveau.getItemCount() > 0) {
            cbNiveau.setSelectedIndex(0);
        }

        if (cbMaitre.getItemCount() > 0) {
            cbMaitre.setSelectedIndex(0);
        }

        txtCodeClasse.setEditable(true);
        tblClasses.clearSelection();
    }

    /**
     * Charge les maîtres dans le combo box
     */
    public void chargerMaitres(List<Maitre> maitres) {

        cbMaitre.removeAllItems();

        for (Maitre m : maitres) {
            cbMaitre.addItem(m.getMatricule());
        }
    }

    /**
     * Retourne la ligne sélectionnée
     */
    public int getSelectedRow() {
        return tblClasses.getSelectedRow();
    }

}