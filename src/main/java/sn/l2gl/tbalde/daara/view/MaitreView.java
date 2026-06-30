package sn.l2gl.tbalde.daara.view;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

import lombok.Getter;
import sn.l2gl.tbalde.daara.model.models.Maitre;

@Getter
public class MaitreView extends JPanel {

    // Champs
    private JTextField txtMatricule;
    private JTextField txtNomComplet;
    private JTextField txtTelephone;
    private JTextField txtRecherche;

    // Boutons
    private JButton btnNouveau;
    private JButton btnEnregistrer;
    private JButton btnSupprimer;
    private JButton btnRechercher;
    private JButton btnToutAfficher;
    private JButton btnExporter;

    // Tableau
    private JTable tblMaitres;
    private DefaultTableModel modelTable;

    public MaitreView() {

        setLayout(new BorderLayout(10, 10));

        // -------------------------
        // Recherche
        // -------------------------

        JPanel panelRecherche = new JPanel(new FlowLayout(FlowLayout.LEFT));

        panelRecherche.add(new JLabel("Recherche :"));

        txtRecherche = new JTextField(20);
        panelRecherche.add(txtRecherche);

        btnRechercher = new JButton("Rechercher");
        btnToutAfficher = new JButton("Tout afficher");

        panelRecherche.add(btnRechercher);
        panelRecherche.add(btnToutAfficher);

        add(panelRecherche, BorderLayout.NORTH);

        // -------------------------
        // Tableau
        // -------------------------

        String[] colonnes = {
                "Matricule",
                "Nom complet",
                "Téléphone"
        };

        modelTable = new DefaultTableModel(colonnes, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }

        };

        tblMaitres = new JTable(modelTable);
        tblMaitres.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        add(new JScrollPane(tblMaitres), BorderLayout.CENTER);

        // -------------------------
        // Formulaire
        // -------------------------

        JPanel panelFormulaire = new JPanel(new GridLayout(8, 1, 5, 5));
        panelFormulaire.setBorder(
                BorderFactory.createTitledBorder("Informations du maître"));

        panelFormulaire.add(new JLabel("Matricule"));

        txtMatricule = new JTextField();
        panelFormulaire.add(txtMatricule);

        panelFormulaire.add(new JLabel("Nom complet"));

        txtNomComplet = new JTextField();
        panelFormulaire.add(txtNomComplet);

        panelFormulaire.add(new JLabel("Téléphone"));

        txtTelephone = new JTextField();
        panelFormulaire.add(txtTelephone);

        btnNouveau = new JButton("Nouveau");
        btnEnregistrer = new JButton("Enregistrer");
        btnSupprimer = new JButton("Supprimer");

        JPanel panelBoutons = new JPanel();

        panelBoutons.add(btnNouveau);
        panelBoutons.add(btnEnregistrer);
        panelBoutons.add(btnSupprimer);

        panelFormulaire.add(panelBoutons);

        add(panelFormulaire, BorderLayout.EAST);

        // -------------------------
        // Export CSV
        // -------------------------

        JPanel panelBas = new JPanel(new FlowLayout(FlowLayout.RIGHT));

        btnExporter = new JButton("Exporter CSV");

        panelBas.add(btnExporter);

        add(panelBas, BorderLayout.SOUTH);

    }

    /**
     * Affiche la liste des maîtres dans le tableau.
     */
    public void afficher(List<Maitre> maitres) {

        modelTable.setRowCount(0);

        for (Maitre m : maitres) {

            modelTable.addRow(new Object[] {
                    m.getMatricule(),
                    m.getNomComplet(),
                    m.getTelephone()
            });

        }

    }

    /**
     * Remplit le formulaire pour une modification.
     */
    public void remplir(Maitre maitre) {

        txtMatricule.setText(maitre.getMatricule());
        txtNomComplet.setText(maitre.getNomComplet());
        txtTelephone.setText(maitre.getTelephone());

        // La clé ne doit pas être modifiée
        txtMatricule.setEditable(false);

    }

    /**
     * Vide le formulaire.
     */
    public void reinitialiser() {

        txtMatricule.setText("");
        txtNomComplet.setText("");
        txtTelephone.setText("");
        txtRecherche.setText("");

        txtMatricule.setEditable(true);

        tblMaitres.clearSelection();

    }

    public int getSelectedRow() {
        return tblMaitres.getSelectedRow();
    }

}