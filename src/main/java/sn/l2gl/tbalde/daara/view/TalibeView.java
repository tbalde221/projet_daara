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
import sn.l2gl.tbalde.daara.model.models.Classe;
import sn.l2gl.tbalde.daara.model.models.Talibe;

@Getter
public class TalibeView extends JPanel {

    // Champs
    private JTextField txtMatricule;
    private JTextField txtPrenom;
    private JTextField txtNom;
    private JTextField txtDateNaissance;
    private JTextField txtNomTuteur;
    private JTextField txtTelephoneTuteur;
    private JTextField txtRecherche;

    // ComboBox
    private JComboBox<String> cbClasse;

    // Boutons
    private JButton btnNouveau;
    private JButton btnEnregistrer;
    private JButton btnSupprimer;
    private JButton btnRechercher;
    private JButton btnToutAfficher;
    private JButton btnExporter;

    // Tableau
    private JTable tblTalibes;
    private DefaultTableModel modelTable;

    public TalibeView() {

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
                "Matricule",
                "Prénom",
                "Nom",
                "Date naissance",
                "Classe",
                "Nom tuteur",
                "Téléphone"
        };

        modelTable = new DefaultTableModel(colonnes, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }

        };

        tblTalibes = new JTable(modelTable);
        tblTalibes.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        add(new JScrollPane(tblTalibes), BorderLayout.CENTER);

        // -----------------------------------
        // Formulaire
        // -----------------------------------

        JPanel panelFormulaire = new JPanel(new GridLayout(14, 1, 5, 5));
        panelFormulaire.setBorder(
                BorderFactory.createTitledBorder("Informations du Talibé"));

        panelFormulaire.add(new JLabel("Matricule"));

        txtMatricule = new JTextField();
        panelFormulaire.add(txtMatricule);

        panelFormulaire.add(new JLabel("Prénom"));

        txtPrenom = new JTextField();
        panelFormulaire.add(txtPrenom);

        panelFormulaire.add(new JLabel("Nom"));

        txtNom = new JTextField();
        panelFormulaire.add(txtNom);

        panelFormulaire.add(new JLabel("Date de naissance"));

        txtDateNaissance = new JTextField();
        txtDateNaissance.setToolTipText("AAAA-MM-JJ");
        panelFormulaire.add(txtDateNaissance);

        panelFormulaire.add(new JLabel("Classe"));

        cbClasse = new JComboBox<>();
        panelFormulaire.add(cbClasse);

        panelFormulaire.add(new JLabel("Nom du tuteur"));

        txtNomTuteur = new JTextField();
        panelFormulaire.add(txtNomTuteur);

        panelFormulaire.add(new JLabel("Téléphone du tuteur"));

        txtTelephoneTuteur = new JTextField();
        panelFormulaire.add(txtTelephoneTuteur);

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
     * Affiche les talibés dans le tableau
     */
    public void afficher(List<Talibe> talibes) {

        modelTable.setRowCount(0);

        for (Talibe t : talibes) {

            modelTable.addRow(new Object[] {
                    t.getMatricule(),
                    t.getPrenom(),
                    t.getNom(),
                    t.getDateNaissance(),
                    t.getClasse() != null ? t.getClasse().getCodeClasse() : "",
                    t.getNomTuteur(),
                    t.getTelephoneTuteur()
            });

        }
    }

    /**
     * Remplit le formulaire avec les données d’un talibé
     */
    public void remplir(Talibe talibe) {

        txtMatricule.setText(talibe.getMatricule());
        txtPrenom.setText(talibe.getPrenom());
        txtNom.setText(talibe.getNom());

        if (talibe.getDateNaissance() != null) {
            txtDateNaissance.setText(
                    talibe.getDateNaissance().toString());
        }

        txtNomTuteur.setText(talibe.getNomTuteur());
        txtTelephoneTuteur.setText(talibe.getTelephoneTuteur());

        if (talibe.getClasse() != null) {
            cbClasse.setSelectedItem(
                    talibe.getClasse().getCodeClasse());
        }

        txtMatricule.setEditable(false);
    }

    /**
     * Vide le formulaire
     */
    public void reinitialiser() {

        txtMatricule.setText("");
        txtPrenom.setText("");
        txtNom.setText("");
        txtDateNaissance.setText("");
        txtNomTuteur.setText("");
        txtTelephoneTuteur.setText("");
        txtRecherche.setText("");

        if (cbClasse.getItemCount() > 0) {
            cbClasse.setSelectedIndex(0);
        }

        txtMatricule.setEditable(true);
        tblTalibes.clearSelection();
    }

    /**
     * Charge les classes dans le JComboBox
     */
    public void chargerClasses(List<Classe> classes) {

        cbClasse.removeAllItems();

        for (Classe c : classes) {
            cbClasse.addItem(c.getCodeClasse());
        }
    }

    /**
     * Retourne la ligne sélectionnée
     */
    public int getSelectedRow() {
        return tblTalibes.getSelectedRow();
    }

}