package sn.l2gl.tbalde.daara.view;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;

import lombok.Getter;

import java.awt.*;
import java.util.List;

/**
 * Vue pour la gestion des Maîtres (sereigne).
 * <p>
 * Contrats imposés par l'architecture MVC :
 * <ul>
 * <li>Expose UNIQUEMENT des composants Swing via des getters.</li>
 * <li>Fournit {@link #afficher(List)}, {@link #remplir(String[])},
 * {@link #reinitialiser()}.</li>
 * <li>AUCUN accès base de données, AUCUNE logique métier.</li>
 * </ul>
 *
 * Colonnes du modèle de table (ordre fixe pour {@link #afficher(List)}) :
 * matricule | nomComplet | telephone
 */
@Getter
public class MaitreView extends JPanel {

    // ── Constantes ─────────────────────────────────────────────────────────
    private static final String[] COLONNES = { "Matricule", "Nom complet", "Téléphone" };
    private static final Color ACCENT = new Color(34, 85, 51);

    // ── Composants exposés au contrôleur ───────────────────────────────────
    private final JTextField champMatricule = new JTextField(12);
    private final JTextField champNomComplet = new JTextField(20);
    private final JTextField champTelephone = new JTextField(14);
    private final JTextField champRecherche = new JTextField(20);

    private final JButton boutonEnregistrer = new JButton("💾  Enregistrer");
    private final JButton boutonSupprimer = new JButton("🗑  Supprimer");
    private final JButton boutonChercher = new JButton("🔍  Rechercher");
    private final JButton boutonToutAfficher = new JButton("↺  Tout afficher");
    private final JButton boutonExporter = new JButton("📄  Exporter CSV");
    private final JButton boutonNouveauForm = new JButton("✚  Nouveau");

    private final DefaultTableModel tableModel = new DefaultTableModel(COLONNES, 0) {
        @Override
        public boolean isCellEditable(int row, int col) {
            return false;
        }
    };
    private final JTable table = new JTable(tableModel);

    // ── Constructeur ───────────────────────────────────────────────────────

    public MaitreView() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(14, 16, 14, 16));
        setBackground(new Color(250, 250, 250));

        add(buildTitreBandeau(), BorderLayout.NORTH);
        add(buildCentrePanel(), BorderLayout.CENTER);
        add(buildBoutonsBarre(), BorderLayout.SOUTH);

        configTable();
    }

    // ── Construction de l'UI ───────────────────────────────────────────────

    private JPanel buildTitreBandeau() {
        JPanel p = new JPanel(new BorderLayout());
        p.setOpaque(false);
        JLabel lbl = new JLabel("Gestion des Maîtres (Serigne)");
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lbl.setForeground(ACCENT);
        p.add(lbl, BorderLayout.WEST);

        // Zone de recherche à droite
        JPanel recherche = new JPanel(new FlowLayout(FlowLayout.RIGHT, 6, 0));
        recherche.setOpaque(false);
        recherche.add(new JLabel("Recherche :"));
        champRecherche.setToolTipText("Nom du maître");
        recherche.add(champRecherche);
        recherche.add(boutonChercher);
        recherche.add(boutonToutAfficher);
        p.add(recherche, BorderLayout.EAST);
        return p;
    }

    private JSplitPane buildCentrePanel() {
        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT,
                buildTablePanel(), buildFormPanel());
        split.setDividerLocation(580);
        split.setResizeWeight(0.65);
        split.setBorder(null);
        split.setOpaque(false);
        return split;
    }

    private JScrollPane buildTablePanel() {
        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(ACCENT, 1),
                "Liste des maîtres",
                TitledBorder.LEFT, TitledBorder.TOP,
                new Font("Segoe UI", Font.BOLD, 12), ACCENT));
        return scroll;
    }

    private JPanel buildFormPanel() {
        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(ACCENT, 1),
                "Détail / Formulaire",
                TitledBorder.LEFT, TitledBorder.TOP,
                new Font("Segoe UI", Font.BOLD, 12), ACCENT));
        form.setBackground(Color.WHITE);

        GridBagConstraints labelC = new GridBagConstraints();
        labelC.anchor = GridBagConstraints.WEST;
        labelC.insets = new Insets(8, 10, 8, 6);

        GridBagConstraints fieldC = new GridBagConstraints();
        fieldC.fill = GridBagConstraints.HORIZONTAL;
        fieldC.weightx = 1.0;
        fieldC.insets = new Insets(8, 0, 8, 10);

        int row = 0;

        // Matricule
        labelC.gridx = 0;
        labelC.gridy = row;
        form.add(label("Matricule *"), labelC);
        fieldC.gridx = 1;
        fieldC.gridy = row++;
        champMatricule.setToolTipText("Ex : M001");
        form.add(champMatricule, fieldC);

        // Nom complet
        labelC.gridy = row;
        form.add(label("Nom complet *"), labelC);
        fieldC.gridy = row++;
        form.add(champNomComplet, fieldC);

        // Téléphone
        labelC.gridy = row;
        form.add(label("Téléphone"), labelC);
        fieldC.gridy = row++;
        form.add(champTelephone, fieldC);

        // Séparateur + boutons d'action
        GridBagConstraints sepC = new GridBagConstraints();
        sepC.gridx = 0;
        sepC.gridy = row++;
        sepC.gridwidth = 2;
        sepC.fill = GridBagConstraints.HORIZONTAL;
        sepC.insets = new Insets(12, 8, 4, 8);
        form.add(new JSeparator(), sepC);

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        btnPanel.setOpaque(false);
        styleButton(boutonNouveauForm, new Color(108, 117, 125));
        styleButton(boutonEnregistrer, new Color(40, 167, 69));
        styleButton(boutonSupprimer, new Color(220, 53, 69));
        btnPanel.add(boutonNouveauForm);
        btnPanel.add(boutonEnregistrer);
        btnPanel.add(boutonSupprimer);

        GridBagConstraints btnC = new GridBagConstraints();
        btnC.gridx = 0;
        btnC.gridy = row;
        btnC.gridwidth = 2;
        btnC.insets = new Insets(6, 0, 6, 0);
        form.add(btnPanel, btnC);

        // Remplissage vertical
        GridBagConstraints fillC = new GridBagConstraints();
        fillC.gridx = 0;
        fillC.gridy = ++row;
        fillC.weighty = 1.0;
        form.add(Box.createVerticalGlue(), fillC);

        return form;
    }

    private JPanel buildBoutonsBarre() {
        JPanel bar = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 6));
        bar.setOpaque(false);
        styleButton(boutonExporter, new Color(23, 162, 184));
        bar.add(boutonExporter);
        return bar;
    }

    private void configTable() {
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setRowHeight(26);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        table.getTableHeader().setBackground(ACCENT);
        table.getTableHeader().setForeground(Color.WHITE);
        table.setGridColor(new Color(220, 220, 220));
        table.setShowHorizontalLines(true);
        table.setShowVerticalLines(false);
        // Largeurs colonnes
        table.getColumnModel().getColumn(0).setPreferredWidth(90);
        table.getColumnModel().getColumn(1).setPreferredWidth(220);
        table.getColumnModel().getColumn(2).setPreferredWidth(130);
    }

    // ── Méthodes contractuelles (appelées par le contrôleur) ───────────────

    /**
     * Remplace le contenu de la table.
     * Chaque élément de {@code lignes} doit contenir :
     * [matricule, nomComplet, telephone].
     */
    public void afficher(List<String[]> lignes) {
        tableModel.setRowCount(0);
        for (String[] l : lignes)
            tableModel.addRow(l);
    }

    /**
     * Pré-remplit le formulaire pour la modification.
     * 
     * @param donnees [matricule, nomComplet, telephone]
     */
    public void remplir(String[] donnees) {
        champMatricule.setText(donnees[0]);
        champMatricule.setEditable(false); // clé non modifiable
        champNomComplet.setText(donnees[1]);
        champTelephone.setText(donnees.length > 2 ? donnees[2] : "");
    }

    /** Vide le formulaire et rend le champ matricule modifiable (nouveau). */
    public void reinitialiser() {
        champMatricule.setText("");
        champMatricule.setEditable(true);
        champNomComplet.setText("");
        champTelephone.setText("");
        table.clearSelection();
    }

    // ── Utilitaires ────────────────────────────────────────────────────────

    private JLabel label(String txt) {
        JLabel l = new JLabel(txt);
        l.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        return l;
    }

    private void styleButton(JButton btn, Color bg) {
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btn.setBorder(BorderFactory.createEmptyBorder(7, 16, 7, 16));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }

    // ── Getters exposés au contrôleur ──────────────────────────────────────

    // public JTextField getChampMatricule() {
    // return champMatricule;
    // }

    // public JTextField getChampNomComplet() {
    // return champNomComplet;
    // }

    // public JTextField getChampTelephone() {
    // return champTelephone;
    // }

    // public JTextField getChampRecherche() {
    // return champRecherche;
    // }

    // public JButton getBoutonEnregistrer() {
    // return boutonEnregistrer;
    // }

    // public JButton getBoutonSupprimer() {
    // return boutonSupprimer;
    // }

    // public JButton getBoutonChercher() {
    // return boutonChercher;
    // }

    // public JButton getBoutonToutAfficher() {
    // return boutonToutAfficher;
    // }

    // public JButton getBoutonExporter() {
    // return boutonExporter;
    // }

    // public JButton getBoutonNouveauForm() {
    // return boutonNouveauForm;
    // }

    // public JTable getTable() {
    // return table;
    // }

    // public DefaultTableModel getTableModel() {
    // return tableModel;
    // }
}
