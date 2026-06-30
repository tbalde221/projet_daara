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
import sn.l2gl.tbalde.daara.model.models.Progression;
import sn.l2gl.tbalde.daara.model.models.Talibe;

@Getter
public class ProgressionView extends JPanel {

    // Champs
    private JTextField txtSourate;
    private JTextField txtNombreVersets;
    private JTextField txtDateEvaluation;
    private JTextField txtAppreciation;
    private JTextField txtRecherche;

    // ComboBox
    private JComboBox<String> cbTalibe;

    // Boutons
    private JButton btnNouveau;
    private JButton btnEnregistrer;
    private JButton btnSupprimer;
    private JButton btnRechercher;
    private JButton btnToutAfficher;
    private JButton btnExporter;

    // Tableau
    private JTable tblProgressions;
    private DefaultTableModel modelTable;

    public ProgressionView() {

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
                "Talibé",
                "Sourate",
                "Nombre versets",
                "Date évaluation",
                "Appréciation"
        };

        modelTable = new DefaultTableModel(colonnes, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tblProgressions = new JTable(modelTable);
        tblProgressions.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        add(new JScrollPane(tblProgressions), BorderLayout.CENTER);

        // -----------------------------------
        // Formulaire
        // -----------------------------------
        JPanel panelFormulaire = new JPanel(new GridLayout(12, 1, 5, 5));
        panelFormulaire.setBorder(
                BorderFactory.createTitledBorder("Informations de progression"));

        panelFormulaire.add(new JLabel("Talibé"));

        cbTalibe = new JComboBox<>();
        panelFormulaire.add(cbTalibe);

        panelFormulaire.add(new JLabel("Sourate"));

        txtSourate = new JTextField();
        panelFormulaire.add(txtSourate);

        panelFormulaire.add(new JLabel("Nombre de versets"));

        txtNombreVersets = new JTextField();
        panelFormulaire.add(txtNombreVersets);

        panelFormulaire.add(new JLabel("Date évaluation"));

        txtDateEvaluation = new JTextField();
        txtDateEvaluation.setToolTipText("AAAA-MM-JJ");
        panelFormulaire.add(txtDateEvaluation);

        panelFormulaire.add(new JLabel("Appréciation"));

        txtAppreciation = new JTextField();
        panelFormulaire.add(txtAppreciation);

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
     * Affiche les progressions dans le tableau
     */
    public void afficher(List<Progression> progressions) {

        modelTable.setRowCount(0);

        for (Progression p : progressions) {

            modelTable.addRow(new Object[] {
                    p.getTalibe() != null ? p.getTalibe().getMatricule() : "",
                    p.getSourate(),
                    p.getNombreVersets(),
                    p.getDateEvaluation(),
                    p.getAppreciation()
            });

        }
    }

    /**
     * Remplit le formulaire
     */
    public void remplir(Progression progression) {

        txtSourate.setText(progression.getSourate());

        if (progression.getNombreVersets() != null) {
            txtNombreVersets.setText(
                    progression.getNombreVersets().toString());
        }

        if (progression.getDateEvaluation() != null) {
            txtDateEvaluation.setText(
                    progression.getDateEvaluation().toString());
        }

        txtAppreciation.setText(progression.getAppreciation());

        if (progression.getTalibe() != null) {
            cbTalibe.setSelectedItem(
                    progression.getTalibe().getMatricule());
        }
    }

    /**
     * Réinitialise le formulaire
     */
    public void reinitialiser() {

        txtSourate.setText("");
        txtNombreVersets.setText("");
        txtDateEvaluation.setText("");
        txtAppreciation.setText("");
        txtRecherche.setText("");

        if (cbTalibe.getItemCount() > 0) {
            cbTalibe.setSelectedIndex(0);
        }

        tblProgressions.clearSelection();
    }

    /**
     * Charge les talibés dans le combo box
     */
    public void chargerTalibes(List<Talibe> talibes) {

        cbTalibe.removeAllItems();

        for (Talibe t : talibes) {
            cbTalibe.addItem(t.getMatricule());
        }
    }

    /**
     * Retourne la ligne sélectionnée
     */
    public int getSelectedRow() {
        return tblProgressions.getSelectedRow();
    }

}